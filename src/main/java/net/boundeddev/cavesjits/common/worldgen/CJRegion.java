package net.boundeddev.cavesjits.common.worldgen;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

import static terrablender.api.ParameterUtils.*;

public class CJRegion extends Region {
    public CJRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
//        ResourceKey<Biome> ASPEN_FOREST = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("camped", "aspen_forest"));
        ResourceKey<Biome> RED_OXIDE_CAVES = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("cavesjits", "red_oxide_caves"));
        ResourceKey<Biome> MUD_CAVES = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("cavesjits", "mud_caves"));

        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        // Target inland parameters so it won't spawn in oceans
/*
        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.NEUTRAL))
                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
                .continentalness(Continentalness.NEAR_INLAND)
                .erosion(Erosion.EROSION_4, Erosion.EROSION_4)
                .depth(Depth.SURFACE)
                .weirdness(Weirdness.MID_SLICE_NORMAL_DESCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING)
                .build().forEach(point -> builder.add(point, ASPEN_FOREST));
*/

//      Old Red Oxide
/**
        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.NEUTRAL))
                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
                .continentalness(Continentalness.INLAND)
                .erosion(Erosion.FULL_RANGE, Erosion.FULL_RANGE)
                .depth(Depth.UNDERGROUND)
                .weirdness(Weirdness.FULL_RANGE, Weirdness.FULL_RANGE)
                .build().forEach(point -> builder.add(point, RED_OXIDE_CAVES));
**/


//      Red Oxide Caves (Dry / Warm-to-Neutral)
        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.HOT))
                .humidity(Humidity.span(Humidity.ARID, Humidity.DRY))
                .continentalness(Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.MID_INLAND))
                .erosion(Erosion.span(Erosion.EROSION_4, Erosion.EROSION_6))
                .depth(Climate.Parameter.span(0.5F, 1.0F))
                .weirdness(Weirdness.span(Weirdness.MID_SLICE_NORMAL_ASCENDING, Weirdness.HIGH_SLICE_NORMAL_ASCENDING))
                .build().forEach(point -> builder.add(point, RED_OXIDE_CAVES));

//      Mud Caves (Wet / Humid)
        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.COOL, Temperature.WARM))
                .humidity(Humidity.span(Humidity.WET, Humidity.HUMID))
                .continentalness(Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.MID_INLAND))
                .erosion(Erosion.span(Erosion.EROSION_4, Erosion.EROSION_6))
                .depth(Climate.Parameter.span(0.5F, 1.0F))
                .weirdness(Weirdness.span(Weirdness.MID_SLICE_NORMAL_ASCENDING, Weirdness.HIGH_SLICE_NORMAL_ASCENDING))
                .build().forEach(point -> builder.add(point, MUD_CAVES));



//      Sulfur Caves
/**
        new ParameterPointListBuilder()
                .temperature(Temperature.FULL_RANGE)
                .humidity(Humidity.FULL_RANGE)
                .continentalness(Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.MID_INLAND))
                .erosion(Erosion.span(Erosion.EROSION_4, Erosion.EROSION_6))
                .depth(Depth.UNDERGROUND)
                // Very low weirdness matches vanilla Sulfur Caves and avoids river valleys
                .weirdness(Weirdness.span(Weirdness.MID_SLICE_NORMAL_ASCENDING, Weirdness.HIGH_SLICE_NORMAL_ASCENDING))
                .build().forEach(point -> builder.add(point, YOUR_BIOME_KEY));
**/

        // Add points to the mapper
        builder.build().forEach(mapper);
    }
}