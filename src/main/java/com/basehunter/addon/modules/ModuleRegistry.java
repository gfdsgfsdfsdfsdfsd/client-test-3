package com.basehunter.addon.modules;

import com.basehunter.addon.modules.detection.UndergroundPlayers;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

import java.util.List;
import java.util.function.Supplier;

/** Single place to register every module. To add a feature: write the class, add one line here. */
public final class ModuleRegistry {
    private static final List<Supplier<? extends Module>> MODULES = List.of(
        UndergroundPlayers::new
    );

    public static void registerAll() {
        for (Supplier<? extends Module> m : MODULES) Modules.get().add(m.get());
    }

    private ModuleRegistry() {}
}
