package net.boundeddev.cavesjits.common.worldgen;

import net.boundeddev.cavesjits.CavesJits;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public class CJPlacedFeatures {
    public static final ResourceKey<PlacedFeature> TIDE_CRYSTAL_ORE_PLACED_KEY = registerKey("tide_crystal_ore_placed");
    public static final ResourceKey<PlacedFeature> RUBY_ORE_PLACED_KEY = registerKey("ruby_ore_placed");
    public static final ResourceKey<PlacedFeature> LUMINITE_ORE_PLACED_KEY = registerKey("luminite_ore_placed");
    public static final ResourceKey<PlacedFeature> OVERWORLD_MUDDY_DARKSTEEL_ORE_PLACED_KEY = registerKey("surface_muddy_darksteel_ore_placed");
//    public static final ResourceKey<PlacedFeature> UNDERGROUND_MUDDY_DARKSTEEL_ORE_PLACED_KEY = registerKey("underground_muddy_darksteel_ore_placed");
    public static final ResourceKey<PlacedFeature> UNDERGROUND_MUDDY_ORE_PLACED_KEY = registerKey("underground_muddy_ore_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, TIDE_CRYSTAL_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.OVERWORLD_TIDE_CRYSTAL_ORE_KEY),
                CJOrePlacement.commonOrePlacement(4, HeightRangePlacement.uniform(VerticalAnchor.absolute(-12), VerticalAnchor.absolute(48))));
        register(context, RUBY_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.OVERWORLD_RUBY_ORE_KEY),
                CJOrePlacement.commonOrePlacement(4, HeightRangePlacement.uniform(VerticalAnchor.absolute(-12), VerticalAnchor.absolute(48))));
        register(context, LUMINITE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.OVERWORLD_LUMINITE_ORE_KEY),
                CJOrePlacement.commonOrePlacement(12, HeightRangePlacement.uniform(VerticalAnchor.absolute(35), VerticalAnchor.absolute(208))));
        register(context, OVERWORLD_MUDDY_DARKSTEEL_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.OVERWORLD_MUDDY_DARKSTEEL_ORE_KEY),
                CJOrePlacement.commonOrePlacement(14, HeightRangePlacement.uniform(VerticalAnchor.absolute(45), VerticalAnchor.absolute(208))));
//        register(context, UNDERGROUND_MUDDY_DARKSTEEL_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.UNDERGROUND_MUDDY_DARKSTEEL_ORE_KEY),
//                CJOrePlacement.commonOrePlacement(7, HeightRangePlacement.uniform(VerticalAnchor.absolute(45), VerticalAnchor.absolute(208))));
        register(context, UNDERGROUND_MUDDY_ORE_PLACED_KEY, configuredFeatures.getOrThrow(CJConfiguredFeatures.UNDERGROUND_MUDDY_ORE_KEY),
                CJOrePlacement.commonOrePlacement(7, HeightRangePlacement.uniform(VerticalAnchor.absolute(-48), VerticalAnchor.absolute(32))));

    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
