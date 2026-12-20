package com.basehunter.addon;

import com.basehunter.addon.modules.ModuleRegistry;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

/** Addon entrypoint. Keep this class thin: it only wires registries together. */
public class BaseHunterAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOG.info("Initializing BaseHunter");
        ModuleRegistry.registerAll();
    }

    @Override
    public void onRegisterCategories() {
        // Each category shows up as its own panel in Meteor's click GUI.
        for (Category category : Categories.ALL) Modules.registerCategory(category);
    }

    @Override
    public String getPackage() {
        return "com.basehunter.addon";
    }
}
