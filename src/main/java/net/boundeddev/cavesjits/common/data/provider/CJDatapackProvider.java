package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.worldgen.CJBiomeModifiers;
import net.boundeddev.cavesjits.common.worldgen.CJConfiguredFeatures;
import net.boundeddev.cavesjits.common.worldgen.CJPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CJDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, CJConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, CJPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, CJBiomeModifiers::bootstrap);

    public CJDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(CavesJits.MOD_ID));
    }
}
