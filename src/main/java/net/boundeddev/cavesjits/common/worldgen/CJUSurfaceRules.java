package net.boundeddev.cavesjits.common.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface; // Exactly matches your source line 38

public class CJUSurfaceRules {
    private static final ResourceKey<Biome> BRINECORE_ALES = ResourceKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath("cavesjits", "brinecore_ales")
    );

    public static SurfaceRules.RuleSource makeRules() {
        SurfaceRules.ConditionSource isMyBiome = SurfaceRules.isBiome(BRINECORE_ALES);

        // Uses the correct package location found in your uploaded file
        SurfaceRules.ConditionSource isFloorSurface = SurfaceRules.stoneDepthCheck(
                0,
                false,
                0,
                CaveSurface.FLOOR
        );

        SurfaceRules.ConditionSource isUndergroundDepth = SurfaceRules.stoneDepthCheck(
                1,
                true,
                4,
                CaveSurface.FLOOR
        );

        // The randomized structural noise check overlay rule for magma blocks
        SurfaceRules.ConditionSource magmaNoise = SurfaceRules.noiseCondition(
                ResourceKey.create(Registries.NOISE, ResourceLocation.withDefaultNamespace("surface")),
                -0.15D,
                0.25D
        );

        SurfaceRules.RuleSource magmaBlock = SurfaceRules.state(Blocks.MAGMA_BLOCK.defaultBlockState());
        SurfaceRules.RuleSource cobblestoneBlock = SurfaceRules.state(Blocks.COBBLESTONE.defaultBlockState());
        SurfaceRules.RuleSource stoneBlock = SurfaceRules.state(Blocks.STONE.defaultBlockState());

        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(isMyBiome,
                        SurfaceRules.sequence(
                                // Top Surface Patchwork Rules
                                SurfaceRules.ifTrue(isFloorSurface,
                                        SurfaceRules.sequence(
                                                SurfaceRules.ifTrue(magmaNoise, magmaBlock),
                                                cobblestoneBlock
                                        )
                                ),
                                // Deeper Sub-surface Foundation Rules
                                SurfaceRules.ifTrue(isUndergroundDepth, stoneBlock)
                        )
                )
        );
    }
}
