package com.basehunter.addon;

import meteordevelopment.meteorclient.systems.modules.Category;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

/** One Category = one panel in the click GUI. Add new categories here. */
public final class Categories {
    public static final Category DETECTION = new Category("BH Detection", new ItemStack(Items.SPYGLASS));
    public static final Category CHUNKS = new Category("BH Chunks", new ItemStack(Items.FILLED_MAP));
    public static final Category RENDER = new Category("BH Render", new ItemStack(Items.ENDER_EYE));

    public static final List<Category> ALL = List.of(DETECTION, CHUNKS, RENDER);

    private Categories() {}
}
