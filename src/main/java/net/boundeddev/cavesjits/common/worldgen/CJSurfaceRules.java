package net.boundeddev.cavesjits.common.worldgen;

import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class CJSurfaceRules {
    public static final ResourceKey<Biome> RED_OXIDE_CAVES = ResourceKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath("cavesjits", "red_oxide_caves")
    );

    public static final ResourceKey<Biome> MUD_CAVES = ResourceKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath("cavesjits", "mud_caves")
    );

    public static SurfaceRules.RuleSource makeRules() {
        return SurfaceRules.sequence(
                redOxideCaveRules(),
                mudCaveRules()
                // Add more biome helper methods here, separated by commas
        );
    }

    private static SurfaceRules.RuleSource redOxideCaveRules() {
//        SurfaceRules.RuleSource redOxideCrystal = stateOf("cavesjits", "red_oxide_crystal_block");
        SurfaceRules.RuleSource redOxideCrystal = SurfaceRules.state(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK.get().defaultBlockState());
        SurfaceRules.RuleSource redTerracotta = SurfaceRules.state(Blocks.RED_TERRACOTTA.defaultBlockState());

        SurfaceRules.RuleSource caveFloor = SurfaceRules.ifTrue(
                SurfaceRules.stoneDepthCheck(2, true, 0, CaveSurface.FLOOR),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, -0.15, 1.0), redOxideCrystal),
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, -0.45, -0.15), redTerracotta)
                )
        );

        SurfaceRules.RuleSource caveCeiling = SurfaceRules.ifTrue(
                SurfaceRules.stoneDepthCheck(1, false, 0, CaveSurface.CEILING),
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, 0.05, 1.0), redOxideCrystal)
        );

        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(RED_OXIDE_CAVES),
                SurfaceRules.ifTrue(
                        SurfaceRules.not(SurfaceRules.abovePreliminarySurface()),
                        SurfaceRules.sequence(caveFloor, caveCeiling)
                )
        );
    }

    /**
    private static SurfaceRules.RuleSource mudCaveRules() {
        SurfaceRules.RuleSource mud = SurfaceRules.state(Blocks.MUD.defaultBlockState());
        SurfaceRules.RuleSource packedMud = SurfaceRules.state(Blocks.PACKED_MUD.defaultBlockState());

        SurfaceRules.RuleSource caveFloor = SurfaceRules.ifTrue(
                SurfaceRules.stoneDepthCheck(2, true, 0, CaveSurface.FLOOR),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, -0.1, 1.0), mud),
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, -0.4, -0.1), packedMud)
                )
        );

        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(MUD_CAVES),
                SurfaceRules.ifTrue(
                        SurfaceRules.not(SurfaceRules.abovePreliminarySurface()),
                        caveFloor
                )
        );
    }
    **/

    private static SurfaceRules.RuleSource mudCaveRules() {
//        SurfaceRules.RuleSource mud = SurfaceRules.state(Blocks.MUD.defaultBlockState());
        SurfaceRules.RuleSource packedMud = SurfaceRules.state(Blocks.PACKED_MUD.defaultBlockState());

        SurfaceRules.RuleSource caveFloor = SurfaceRules.ifTrue(
                SurfaceRules.stoneDepthCheck(2, true, 0, CaveSurface.FLOOR),
                SurfaceRules.sequence(
//                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.CAVE_CHEESE, -0.1, 1.0), mud),
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.CAVE_CHEESE, -0.5, -0.2), packedMud),
                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SPAGHETTI_2D_THICKNESS, -0.7, -0.3), packedMud)
                )
        );

        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(MUD_CAVES),
                SurfaceRules.ifTrue(
                        SurfaceRules.not(SurfaceRules.abovePreliminarySurface()),
                        caveFloor
                )
        );
    }

    private static SurfaceRules.RuleSource stateOf(String namespace, String path) {
        Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(namespace, path));
        return SurfaceRules.state(block.defaultBlockState());
    }
}
