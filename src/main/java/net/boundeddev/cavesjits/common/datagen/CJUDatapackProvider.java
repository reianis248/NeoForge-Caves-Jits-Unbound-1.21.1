package net.boundeddev.cavesjits.common.datagen;

import net.boundeddev.cavesjits.CavesJitsUnbound;
import net.boundeddev.cavesjits.common.worldgen.CJUBiomeModifiers;
import net.boundeddev.cavesjits.common.worldgen.CJUConfiguredFeatures;
import net.boundeddev.cavesjits.common.worldgen.CJUPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CJUDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, CJUConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, CJUPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, CJUBiomeModifiers::bootstrap);

    public CJUDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(CavesJitsUnbound.MOD_ID));
    }
}
