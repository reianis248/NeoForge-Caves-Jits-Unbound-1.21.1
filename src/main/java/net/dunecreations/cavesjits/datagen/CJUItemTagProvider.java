package net.dunecreations.cavesjits.datagen;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.dunecreations.cavesjits.item.CJUTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CJUItemTagProvider extends ItemTagsProvider {
    public CJUItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CavesJitsUnbound.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
//        tag(ModTags.Items.EXAMPLE_TAG)
//                .add(CaveMineralItems.EXAMPLE_ITEM.get());

        tag(ItemTags.SWORDS)
                .add(CJUTools.BRINECORE_SWORD.get())
                .add(CJUTools.TIDE_CRYSTAL_SWORD.get())
                .add(CJUTools.RUBY_SWORD.get())
                .add(CJUTools.AMETHYST_SWORD.get())
                .add(CJUTools.EMERALD_SWORD.get())
                .add(CJUTools.LUMINITE_SWORD.get())
                .add(CJUTools.DARKSTEEL_SWORD.get());
        tag(ItemTags.AXES)
                .add(CJUTools.BRINECORE_AXE.get())
                .add(CJUTools.TIDE_CRYSTAL_AXE.get())
                .add(CJUTools.RUBY_AXE.get())
                .add(CJUTools.AMETHYST_AXE.get())
                .add(CJUTools.EMERALD_AXE.get())
                .add(CJUTools.LUMINITE_AXE.get())
                .add(CJUTools.DARKSTEEL_AXE.get());
        tag(ItemTags.PICKAXES)
                .add(CJUTools.BRINECORE_PICKAXE.get())
                .add(CJUTools.TIDE_CRYSTAL_PICKAXE.get())
                .add(CJUTools.RUBY_AXE.get())
                .add(CJUTools.AMETHYST_AXE.get())
                .add(CJUTools.EMERALD_AXE.get())
                .add(CJUTools.LUMINITE_AXE.get())
                .add(CJUTools.DARKSTEEL_AXE.get());
        tag(ItemTags.SHOVELS)
                .add(CJUTools.BRINECORE_SHOVEL.get())
                .add(CJUTools.TIDE_CRYSTAL_SHOVEL.get())
                .add(CJUTools.RUBY_SHOVEL.get())
                .add(CJUTools.AMETHYST_SHOVEL.get())
                .add(CJUTools.EMERALD_SHOVEL.get())
                .add(CJUTools.LUMINITE_SHOVEL.get())
                .add(CJUTools.DARKSTEEL_SHOVEL.get());
        tag(ItemTags.HOES)
                .add(CJUTools.BRINECORE_HOE.get())
                .add(CJUTools.TIDE_CRYSTAL_HOE.get())
                .add(CJUTools.RUBY_HOE.get())
                .add(CJUTools.AMETHYST_HOE.get())
                .add(CJUTools.EMERALD_HOE.get())
                .add(CJUTools.LUMINITE_HOE.get())
                .add(CJUTools.DARKSTEEL_HOE.get());
    }
}
