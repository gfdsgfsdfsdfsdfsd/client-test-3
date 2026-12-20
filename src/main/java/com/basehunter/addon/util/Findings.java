package com.basehunter.addon.util;

import net.minecraft.core.BlockPos;

/** Shared result type so every detector reports in the same shape (used later by a results list / renderer). */
public record Findings(String source, String label, BlockPos pos, int score) {}
