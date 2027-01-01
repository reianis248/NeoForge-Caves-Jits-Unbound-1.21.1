package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.util.CJTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static net.boundeddev.cavesjits.CavesJits.*;

public class CJBiomeTagProvider extends BiomeTagsProvider {
    public CJBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, CavesJits.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
//        tag(CJTags.Biomes.CAVE_BIOMES)
//                .addOptional(ResourceLocation.fromNamespaceAndPath("cavesjits", "red_oxide_caves"));

        ResourceKey<Biome> redOxideCaves = ResourceKey.create(
                Registries.BIOME,
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "red_oxide_caves")
        );
        ResourceKey<Biome> mudCaves = ResourceKey.create(
                Registries.BIOME,
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "mud_caves")
        );

        this.tag(CJTags.Biomes.CAVE_BIOMES)
                .add(redOxideCaves)
                .add(mudCaves);

        this.tag(CJTags.Biomes.IS_MUD_CAVE)
                .add(mudCaves);


        tag(Tags.Biomes.IS_UNDERGROUND)
                .addTag(CJTags.Biomes.CAVE_BIOMES);

        tag(Tags.Biomes.IS_CAVE)
                .addTag(CJTags.Biomes.CAVE_BIOMES);

        tag(Tags.Biomes.IS_OVERWORLD)
                .addTag(CJTags.Biomes.CAVE_BIOMES);
    }
}
