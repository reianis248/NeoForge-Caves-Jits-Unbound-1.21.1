package net.boundeddev.cavesjits.common.world.feature;

import net.boundeddev.cavesjits.common.world.feature.configurations.CJCavePocketConfiguration;
import net.boundeddev.cavesjits.common.world.feature.configurations.NbtConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JitFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, "cavesjits");

    public static final DeferredHolder<Feature<?>, Feature<CJCavePocketConfiguration>> CJU_CAVE_POCKET =
            FEATURES.register("cju_cave_pocket", () -> new CJCavePocketFeature(CJCavePocketConfiguration.CODEC));
    public static final DeferredHolder<Feature<?>, NbtFeature> NBT_FEATURE =
            FEATURES.register("nbt_feature", () -> new NbtFeature(NbtConfig.CODEC));
}