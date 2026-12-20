package com.basehunter.addon.modules.detection;

import com.basehunter.addon.Categories;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Flags other players who are underground (no sky access above them and below a Y limit).
 * A player staying underground near a spot is a decent hint of a base or stash.
 */
public class UndergroundPlayers extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> maxY = sgGeneral.add(new IntSetting.Builder()
        .name("max-y")
        .description("Only flag players at or below this Y level.")
        .defaultValue(50)
        .range(-64, 320)
        .sliderRange(-64, 128)
        .build());

    private final Setting<Integer> cooldownSeconds = sgGeneral.add(new IntSetting.Builder()
        .name("cooldown-seconds")
        .description("Minimum time between alerts for the same player.")
        .defaultValue(30)
        .min(1)
        .sliderMax(300)
        .build());

    private final Setting<Boolean> requireNoSky = sgGeneral.add(new BoolSetting.Builder()
        .name("require-no-sky")
        .description("Only flag players with no open sky above them.")
        .defaultValue(true)
        .build());

    private final Map<UUID, Long> lastAlert = new HashMap<>();

    public UndergroundPlayers() {
        super(Categories.DETECTION, "underground-players", "Flags other players that are underground.");
    }

    @Override
    public void onDeactivate() {
        lastAlert.clear();
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (mc.level == null || mc.player == null) return;

        long now = System.currentTimeMillis();
        for (Player player : mc.level.players()) {
            if (player == mc.player) continue;

            BlockPos pos = player.blockPosition();
            if (pos.getY() > maxY.get()) continue;
            if (requireNoSky.get() && mc.level.canSeeSky(pos)) continue;

            Long last = lastAlert.get(player.getUUID());
            if (last != null && now - last < cooldownSeconds.get() * 1000L) continue;
            lastAlert.put(player.getUUID(), now);

            info("%s underground at (highlight)%d %d %d(default).",
                player.getGameProfile().name(), pos.getX(), pos.getY(), pos.getZ());
        }
    }
}
