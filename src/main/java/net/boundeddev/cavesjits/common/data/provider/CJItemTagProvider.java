package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CJTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CJItemTagProvider extends ItemTagsProvider {
    public CJItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                             CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CavesJits.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
//        tag(ModTags.Items.EXAMPLE_TAG)
//                .add(CaveMineralItems.EXAMPLE_ITEM.get());

        tag(ItemTags.SWORDS)
                .add(CJTools.BRINECORE_SWORD.get())
                .add(CJTools.TIDE_CRYSTAL_SWORD.get())
                .add(CJTools.RUBY_SWORD.get())
                .add(CJTools.AMETHYST_SWORD.get())
                .add(CJTools.EMERALD_SWORD.get())
                .add(CJTools.RED_OXIDE_SWORD.get())
                .add(CJTools.LUMINITE_SWORD.get())
                .add(CJTools.DARKSTEEL_SWORD.get());
        tag(ItemTags.AXES)
                .add(CJTools.BRINECORE_AXE.get())
                .add(CJTools.TIDE_CRYSTAL_AXE.get())
                .add(CJTools.RUBY_AXE.get())
                .add(CJTools.AMETHYST_AXE.get())
                .add(CJTools.EMERALD_AXE.get())
                .add(CJTools.RED_OXIDE_AXE.get())
                .add(CJTools.LUMINITE_AXE.get())
                .add(CJTools.DARKSTEEL_AXE.get());
        tag(ItemTags.PICKAXES)
                .add(CJTools.BRINECORE_PICKAXE.get())
                .add(CJTools.TIDE_CRYSTAL_PICKAXE.get())
                .add(CJTools.RUBY_AXE.get())
                .add(CJTools.AMETHYST_AXE.get())
                .add(CJTools.EMERALD_AXE.get())
                .add(CJTools.RED_OXIDE_AXE.get())
                .add(CJTools.LUMINITE_AXE.get())
                .add(CJTools.DARKSTEEL_AXE.get());
        tag(ItemTags.SHOVELS)
                .add(CJTools.BRINECORE_SHOVEL.get())
                .add(CJTools.TIDE_CRYSTAL_SHOVEL.get())
                .add(CJTools.RUBY_SHOVEL.get())
                .add(CJTools.AMETHYST_SHOVEL.get())
                .add(CJTools.EMERALD_SHOVEL.get())
                .add(CJTools.RED_OXIDE_SHOVEL.get())
                .add(CJTools.LUMINITE_SHOVEL.get())
                .add(CJTools.DARKSTEEL_SHOVEL.get());
        tag(ItemTags.HOES)
                .add(CJTools.BRINECORE_HOE.get())
                .add(CJTools.TIDE_CRYSTAL_HOE.get())
                .add(CJTools.RUBY_HOE.get())
                .add(CJTools.AMETHYST_HOE.get())
                .add(CJTools.EMERALD_HOE.get())
                .add(CJTools.RED_OXIDE_HOE.get())
                .add(CJTools.LUMINITE_HOE.get())
                .add(CJTools.DARKSTEEL_HOE.get());
    }
}
