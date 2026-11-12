package net.boundeddev.cavesjits.common.datagen;

import net.boundeddev.cavesjits.CavesJitsUnbound;
import net.boundeddev.cavesjits.common.block.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.item.util.CJUTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CJUBlockTagProvider extends BlockTagsProvider {
    public CJUBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CavesJitsUnbound.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(CaveMineralBlocks.BRINECORE.get())
                .add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get())
                .add(CaveMineralBlocks.RUBY_ORE.get())
                .add(CaveMineralBlocks.BURIED_LUMINITE_ORE.get())
                .add(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(CaveMineralBlocks.BRINECORE.get())
                .add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get())
                .add(CaveMineralBlocks.RUBY_ORE.get())
                .add(CaveMineralBlocks.BURIED_LUMINITE_ORE.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get());

        tag(CJUTags.Blocks.MUD_ORE_REPLACEABLES)
                .add(Blocks.MUD)
                .add(Blocks.MUDDY_MANGROVE_ROOTS);

        tag(CJUTags.Blocks.SAND_ORE_REPLACEABLES)
                .add(Blocks.SAND)
                .add(Blocks.SUSPICIOUS_SAND)
                .add(Blocks.SANDSTONE);
    }
}
