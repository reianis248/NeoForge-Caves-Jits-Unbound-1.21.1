package net.dunecreations.cavesjits.worldgen;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.dunecreations.cavesjits.block.CaveMineralBlocks;
import net.dunecreations.cavesjits.item.util.ModTags;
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

import java.util.List;

public class ModConfiguredFeatures {
    // CF -> PF -> BM
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_TIDE_CRYSTAL_ORE_KEY = registerKey("tide_crystal_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_RUBY_ORE_KEY = registerKey("ruby_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_LUMINITE_ORE_KEY = registerKey("buried_luminite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_MUDDY_DARKSTEEL_ORE_KEY = registerKey("muddy_darksteel_ore");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest sandReplaceables = new TagMatchTest(ModTags.Blocks.SAND_REPLACEABLES);
        RuleTest mudReplaceables = new TagMatchTest(ModTags.Blocks.MUD_REPLACEABLES);

        List<OreConfiguration.TargetBlockState> overworldTideCrystalOres = List.of(
                OreConfiguration.target(stoneReplaceables, CaveMineralBlocks.TIDE_CRYSTAL_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> overworldRubyOres = List.of(
                OreConfiguration.target(stoneReplaceables, CaveMineralBlocks.RUBY_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> overworldMudOres = List.of(
                OreConfiguration.target(mudReplaceables, CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> overworldSandOres =List.of(
                OreConfiguration.target(sandReplaceables, CaveMineralBlocks.BURIED_LUMINITE_ORE.get().defaultBlockState())
        );

        register(context, OVERWORLD_TIDE_CRYSTAL_ORE_KEY, Feature.ORE, new OreConfiguration(overworldTideCrystalOres, 5));
        register(context, OVERWORLD_RUBY_ORE_KEY, Feature.ORE, new OreConfiguration(overworldRubyOres, 3));
        register(context, OVERWORLD_LUMINITE_ORE_KEY, Feature.ORE, new  OreConfiguration(overworldSandOres, 11));
        register(context, OVERWORLD_MUDDY_DARKSTEEL_ORE_KEY, Feature.SCATTERED_ORE, new  OreConfiguration(overworldMudOres, 7));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CavesJitsUnbound.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
