package net.boundeddev.cavesjits.common.data;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.data.provider.*;
import net.boundeddev.cavesjits.common.data.provider.lang.CJEnglishLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = CavesJits.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(CJBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        generator.addProvider(event.includeServer(), new CJRecipeProvider(packOutput, lookupProvider));

        BlockTagsProvider blockTagsProvider = new CJBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new CJItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new CJBiomeTagProvider(packOutput, lookupProvider, existingFileHelper));

        generator.addProvider(event.includeServer(), new CJDataMapProvider(packOutput, lookupProvider));

        generator.addProvider(event.includeServer(), new CJEnglishLanguageProvider(packOutput, "en_us"));

        generator.addProvider(event.includeClient(), new CJItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new CJBlockStateProvider(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(), new CJDatapackProvider(packOutput, lookupProvider));
    }
}
