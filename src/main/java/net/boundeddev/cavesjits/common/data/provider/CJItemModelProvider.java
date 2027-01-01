package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.boundeddev.cavesjits.common.item.CJTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class CJItemModelProvider extends ItemModelProvider {
    public CJItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CavesJits.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(CaveMineralItems.BRINECORE_SHARD.get());
        basicItem(CaveMineralItems.TIDE_CRYSTAL.get());
        basicItem(CaveMineralItems.RUBY.get());
        basicItem(CaveMineralItems.LUMINITE_SHARD.get());
        basicItem(CaveMineralItems.RAW_DARKSTEEL.get());
        basicItem(CaveMineralItems.DARKSTEEL_INGOT.get());
        basicItem(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get());


        handheldItem(CJTools.BRINECORE_SWORD.get());
        handheldItem(CJTools.BRINECORE_AXE.get());
        handheldItem(CJTools.BRINECORE_PICKAXE.get());
        handheldItem(CJTools.BRINECORE_SHOVEL.get());
        handheldItem(CJTools.BRINECORE_HOE.get());

        handheldItem(CJTools.TIDE_CRYSTAL_SWORD.get());
        handheldItem(CJTools.TIDE_CRYSTAL_AXE.get());
        handheldItem(CJTools.TIDE_CRYSTAL_PICKAXE.get());
        handheldItem(CJTools.TIDE_CRYSTAL_SHOVEL.get());
        handheldItem(CJTools.TIDE_CRYSTAL_HOE.get());

        handheldItem(CJTools.RUBY_SWORD.get());
        handheldItem(CJTools.RUBY_AXE.get());
        handheldItem(CJTools.RUBY_PICKAXE.get());
        handheldItem(CJTools.RUBY_SHOVEL.get());
        handheldItem(CJTools.RUBY_HOE.get());

        handheldItem(CJTools.AMETHYST_SWORD.get());
        handheldItem(CJTools.AMETHYST_AXE.get());
        handheldItem(CJTools.AMETHYST_PICKAXE.get());
        handheldItem(CJTools.AMETHYST_SHOVEL.get());
        handheldItem(CJTools.AMETHYST_HOE.get());

        handheldItem(CJTools.EMERALD_SWORD.get());
        handheldItem(CJTools.EMERALD_AXE.get());
        handheldItem(CJTools.EMERALD_PICKAXE.get());
        handheldItem(CJTools.EMERALD_SHOVEL.get());
        handheldItem(CJTools.EMERALD_HOE.get());

        handheldItem(CJTools.LUMINITE_SWORD.get());
        handheldItem(CJTools.LUMINITE_AXE.get());
        handheldItem(CJTools.LUMINITE_PICKAXE.get());
        handheldItem(CJTools.LUMINITE_SHOVEL.get());
        handheldItem(CJTools.LUMINITE_HOE.get());

        handheldItem(CJTools.DARKSTEEL_SWORD.get());
        handheldItem(CJTools.DARKSTEEL_AXE.get());
        handheldItem(CJTools.DARKSTEEL_PICKAXE.get());
        handheldItem(CJTools.DARKSTEEL_SHOVEL.get());
        handheldItem(CJTools.DARKSTEEL_HOE.get());

        handheldItem(CJTools.RED_OXIDE_SWORD.get());
        handheldItem(CJTools.RED_OXIDE_AXE.get());
        handheldItem(CJTools.RED_OXIDE_PICKAXE.get());
        handheldItem(CJTools.RED_OXIDE_SHOVEL.get());
        handheldItem(CJTools.RED_OXIDE_HOE.get());
    }
}
