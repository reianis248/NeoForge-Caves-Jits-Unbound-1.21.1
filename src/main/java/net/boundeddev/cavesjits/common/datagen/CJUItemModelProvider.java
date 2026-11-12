package net.boundeddev.cavesjits.common.datagen;

import net.boundeddev.cavesjits.CavesJitsUnbound;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.boundeddev.cavesjits.common.item.CJUTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class CJUItemModelProvider extends ItemModelProvider {
    public CJUItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CavesJitsUnbound.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(CaveMineralItems.BRINECORE_SHARD.get());
        basicItem(CaveMineralItems.TIDE_CRYSTAL.get());
        basicItem(CaveMineralItems.RUBY.get());
        basicItem(CaveMineralItems.LUMINITE_SHARD.get());
        basicItem(CaveMineralItems.RAW_DARKSTEEL.get());
        basicItem(CaveMineralItems.DARKSTEEL_INGOT.get());


        handheldItem(CJUTools.BRINECORE_SWORD.get());
        handheldItem(CJUTools.BRINECORE_AXE.get());
        handheldItem(CJUTools.BRINECORE_PICKAXE.get());
        handheldItem(CJUTools.BRINECORE_SHOVEL.get());
        handheldItem(CJUTools.BRINECORE_HOE.get());

        handheldItem(CJUTools.TIDE_CRYSTAL_SWORD.get());
        handheldItem(CJUTools.TIDE_CRYSTAL_AXE.get());
        handheldItem(CJUTools.TIDE_CRYSTAL_PICKAXE.get());
        handheldItem(CJUTools.TIDE_CRYSTAL_SHOVEL.get());
        handheldItem(CJUTools.TIDE_CRYSTAL_HOE.get());

        handheldItem(CJUTools.RUBY_SWORD.get());
        handheldItem(CJUTools.RUBY_AXE.get());
        handheldItem(CJUTools.RUBY_PICKAXE.get());
        handheldItem(CJUTools.RUBY_SHOVEL.get());
        handheldItem(CJUTools.RUBY_HOE.get());

        handheldItem(CJUTools.AMETHYST_SWORD.get());
        handheldItem(CJUTools.AMETHYST_AXE.get());
        handheldItem(CJUTools.AMETHYST_PICKAXE.get());
        handheldItem(CJUTools.AMETHYST_SHOVEL.get());
        handheldItem(CJUTools.AMETHYST_HOE.get());

        handheldItem(CJUTools.EMERALD_SWORD.get());
        handheldItem(CJUTools.EMERALD_AXE.get());
        handheldItem(CJUTools.EMERALD_PICKAXE.get());
        handheldItem(CJUTools.EMERALD_SHOVEL.get());
        handheldItem(CJUTools.EMERALD_HOE.get());

        handheldItem(CJUTools.LUMINITE_SWORD.get());
        handheldItem(CJUTools.LUMINITE_AXE.get());
        handheldItem(CJUTools.LUMINITE_PICKAXE.get());
        handheldItem(CJUTools.LUMINITE_SHOVEL.get());
        handheldItem(CJUTools.LUMINITE_HOE.get());

        handheldItem(CJUTools.DARKSTEEL_SWORD.get());
        handheldItem(CJUTools.DARKSTEEL_AXE.get());
        handheldItem(CJUTools.DARKSTEEL_PICKAXE.get());
        handheldItem(CJUTools.DARKSTEEL_SHOVEL.get());
        handheldItem(CJUTools.DARKSTEEL_HOE.get());
    }
}
