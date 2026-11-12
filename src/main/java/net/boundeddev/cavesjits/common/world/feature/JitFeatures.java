package net.boundeddev.cavesjits.common.world.feature;

import net.boundeddev.cavesjits.common.world.feature.configurations.CJUCavePocketConfiguration;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JitFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, "cavesjits");

    public static final DeferredHolder<Feature<?>, Feature<CJUCavePocketConfiguration>> CJU_CAVE_POCKET =
            FEATURES.register("cju_cave_pocket", () -> new CJUCavePocketFeature(CJUCavePocketConfiguration.CODEC));
}