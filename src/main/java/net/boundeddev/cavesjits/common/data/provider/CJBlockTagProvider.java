package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.util.CJTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks.*;

public class CJBlockTagProvider extends BlockTagsProvider {
    public CJBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CavesJits.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(CJTags.Blocks.MUDDY_ORE)
                .add(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE.get())
                .add(CaveMineralBlocks.MUDDY_LUMINITE_ORE.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BRINECORE.get())
                .add(TIDE_CRYSTAL_ORE.get())
                .add(RUBY_ORE.get())
                .add(BURIED_LUMINITE_ORE.get())
                .add(MUDDY_LUMINITE_ORE.get())
                .add(MUDDY_DARKSTEEL_ORE.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BRINECORE.get())
                .add(TIDE_CRYSTAL_ORE.get())
                .add(RUBY_ORE.get())
                .add(BURIED_LUMINITE_ORE.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(MUDDY_DARKSTEEL_ORE.get())
                .add(MUDDY_LUMINITE_ORE.get());

        tag(CJTags.Blocks.MUD_ORE_REPLACEABLES)
                .add(Blocks.PACKED_MUD);

        tag(CJTags.Blocks.SAND_ORE_REPLACEABLES)
                .add(Blocks.SAND)
                .add(Blocks.SANDSTONE);
    }
}
