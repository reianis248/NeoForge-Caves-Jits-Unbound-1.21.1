package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class CJDataMapProvider extends DataMapProvider {
    public CJDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(CaveMineralItems.LUMINITE_SHARD.getId(), new FurnaceFuel(1200), false);
    }
}
