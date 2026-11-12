package net.boundeddev.cavesjits.common.datagen;

import net.boundeddev.cavesjits.common.block.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class CJUBlockLootTableProvider extends BlockLootSubProvider {
    protected CJUBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
//        Drops The Block Itself.

//        dropSelf(CaveMineralBlocks.EXAMPLE_BLOCK);


//        Drops a Minimum to Maximum Amount of Item(s).

//        add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(),
//                block -> createMultipleOreDrops(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(), CaveMineralItems.TIDE_CRYSTAL.get(), 1, 3));

        dropSelf(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK.get());
        dropSelf(CaveMineralBlocks.SALT_CRYSTAL_BLOCK.get());

        add(CaveMineralBlocks.BRINECORE.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.BRINECORE.get(), CaveMineralItems.BRINECORE_SHARD.get(), 1, 2));
        add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(), CaveMineralItems.TIDE_CRYSTAL.get(), 1, 3));
        add(CaveMineralBlocks.RUBY_ORE.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.RUBY_ORE.get(), CaveMineralItems.RUBY.get(),  1, 2));
        add(CaveMineralBlocks.BURIED_LUMINITE_ORE.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.BURIED_LUMINITE_ORE.get(), CaveMineralItems.LUMINITE_SHARD.get(),  1, 2));
        add(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get(), CaveMineralItems.RAW_DARKSTEEL.get(), 1, 4));
        add(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK.get(),
                block -> createMultipleOreDrops(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK.get(), CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get(), 1, 3));
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return CaveMineralBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
