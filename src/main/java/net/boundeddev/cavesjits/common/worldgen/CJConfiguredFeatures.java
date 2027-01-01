package net.boundeddev.cavesjits.common.worldgen;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.util.CJTags;
import net.boundeddev.cavesjits.common.world.feature.JitFeatures;
import net.boundeddev.cavesjits.common.world.feature.configurations.NbtConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import com.boundedteam.cogwork.common.utility.config.CogworkTagOreConfig;
import com.boundedteam.cogwork.common.utility.CogworkFeatures;

import java.util.List;

public class CJConfiguredFeatures {
    // CF -> PF -> BM
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_TIDE_CRYSTAL_ORE_KEY = registerKey("tide_crystal_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_RUBY_ORE_KEY = registerKey("ruby_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_LUMINITE_ORE_KEY = registerKey("buried_luminite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_MUDDY_DARKSTEEL_ORE_KEY = registerKey("surface_muddy_darksteel_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROUND_MUDDY_DARKSTEEL_ORE_KEY = registerKey("underground_muddy_darksteel_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROUND_MUDDY_LUMINITE_ORE_KEY = registerKey("underground_muddy_luminite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROUND_MUDDY_ORE_KEY = registerKey("underground_muddy_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WATERPLUT_KEY = registerKey("waterplut");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        context.register(WATERPLUT_KEY, new ConfiguredFeature<>(
                JitFeatures.NBT.get(),
                new NbtConfig(List.of(
                        ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, "red_oxide_type/golden_birch")
                ))
        ));


        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest sandReplaceables = new TagMatchTest(CJTags.Blocks.SAND_ORE_REPLACEABLES);
        RuleTest darksteelMudReplaceables = new TagMatchTest(CJTags.Blocks.MUD_ORE_REPLACEABLES);
        RuleTest luminiteMudReplaceables = new TagMatchTest(CJTags.Blocks.MUD_ORE_REPLACEABLES);
        RuleTest mudReplaceables = new TagMatchTest(CJTags.Blocks.MUD_ORE_REPLACEABLES);

        List<OreConfiguration.TargetBlockState> overworldTideCrystalOres = List.of(
                OreConfiguration.target(stoneReplaceables, CaveMineralBlocks.TIDE_CRYSTAL_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> overworldRubyOres = List.of(
                OreConfiguration.target(stoneReplaceables, CaveMineralBlocks.RUBY_ORE.get().defaultBlockState())
        );

        List<OreConfiguration.TargetBlockState> overworldMudOres = List.of(
                OreConfiguration.target(darksteelMudReplaceables, CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get().defaultBlockState())
        );

        /**
        List<OreConfiguration.TargetBlockState> undergroundMudOres = List.of(
                OreConfiguration.target(darksteelMudReplaceables, CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get().defaultBlockState()),
                OreConfiguration.target(luminiteMudReplaceables, CaveMineralBlocks.MUDDY_LUMINITE_ORE.get().defaultBlockState())
        );
        **/
        List<OreConfiguration.TargetBlockState> overworldSandOres =List.of(
                OreConfiguration.target(sandReplaceables, CaveMineralBlocks.BURIED_LUMINITE_ORE.get().defaultBlockState())
        );

        register(context, OVERWORLD_TIDE_CRYSTAL_ORE_KEY, Feature.ORE, new OreConfiguration(overworldTideCrystalOres, 5));
        register(context, OVERWORLD_RUBY_ORE_KEY, Feature.ORE, new OreConfiguration(overworldRubyOres, 3));
        register(context, OVERWORLD_LUMINITE_ORE_KEY, Feature.ORE, new  OreConfiguration(overworldSandOres, 11));
        register(context, OVERWORLD_MUDDY_DARKSTEEL_ORE_KEY, Feature.ORE, new  OreConfiguration(overworldMudOres, 7));
//        register(context, UNDERGROUND_MUDDY_DARKSTEEL_ORE_KEY, Feature.ORE, new  OreConfiguration(undergroundMudOres, 4));
//        register(context, UNDERGROUND_MUDDY_LUMINITE_ORE_KEY, Feature.ORE, new  OreConfiguration(undergroundMudOres, 4));

        /* Mud Tag */
        register(
                context,
                UNDERGROUND_MUDDY_ORE_KEY,
                CogworkFeatures.TAG_ORE.get(),
                new CogworkTagOreConfig(mudReplaceables, CJTags.Blocks.MUDDY_ORE, 16)
        );
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
