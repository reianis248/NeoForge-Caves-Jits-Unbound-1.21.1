package net.boundeddev.cavesjits.common.worldgen;

import net.boundeddev.cavesjits.common.util.CJTags;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import static net.boundeddev.cavesjits.CavesJits.*;
import static net.minecraft.world.level.biome.Biomes.*;

public class CJBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_TIDE_CRYSTAL_ORE = registerKey("add_tide_crystal_ore");
    public static final ResourceKey<BiomeModifier> ADD_RUBY_ORE = registerKey("add_ruby_ore");
    public static final ResourceKey<BiomeModifier> ADD_SAND_ORE = registerKey("add_sand_ore");
    public static final ResourceKey<BiomeModifier> ADD_SURFACE_MUDDY_ORE = registerKey("add_surface_muddy_ore");
    public static final ResourceKey<BiomeModifier> ADD_UNDERGROUND_MUDDY_DARKSTEEL_ORE = registerKey("add_underground_muddy_darksteel_ore");
    public static final ResourceKey<BiomeModifier> ADD_UNDERGROUND_MUDDY_ORE = registerKey("add_underground_muddy_ore");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        // CF -> PF -> BM
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

// Exmaple Biome Tag Generation
//      context.register(ADD_EXAMPLE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
//              biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
//              HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.EXAMPLE_ORE_PLACED_KEY)),
//              GenerationStep.Decoration.UNDERGROUND_ORES
//      ));


// Exmaple Biome Generation
//      context.register(ADD_EXAMPLE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
//              HolderSet.direct(biomes.getOrThrow(Biomes.BIOME)),
//              HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.EXAMPLE_ORE_PLACED_KEY)),
//              GenerationStep.Decoration.UNDERGROUND_ORES
//      ));

        context.register(ADD_TIDE_CRYSTAL_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.TIDE_CRYSTAL_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_RUBY_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.RUBY_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_SAND_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(DESERT)),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.LUMINITE_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_SURFACE_MUDDY_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(MANGROVE_SWAMP)),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.OVERWORLD_MUDDY_DARKSTEEL_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        /**
        context.register(ADD_UNDERGROUND_MUDDY_DARKSTEEL_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(CJTags.Biomes.IS_MUD_CAVE),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.UNDERGROUND_MUDDY_DARKSTEEL_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        **/
        context.register(ADD_UNDERGROUND_MUDDY_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(CJTags.Biomes.IS_MUD_CAVE),
                HolderSet.direct(placedFeatures.getOrThrow(CJPlacedFeatures.UNDERGROUND_MUDDY_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));

    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(MOD_ID, name));
    }
}
