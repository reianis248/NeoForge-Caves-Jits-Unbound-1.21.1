package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class CJBlockStateProvider extends BlockStateProvider {
    public CJBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CavesJits.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(CaveMineralBlocks.BRINECORE);
        blockWithItem(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
        blockWithItem(CaveMineralBlocks.RUBY_ORE);
        blockWithItem(CaveMineralBlocks.BURIED_LUMINITE_ORE);
        blockWithItem(CaveMineralBlocks.MUDDY_LUMINITE_ORE);
        blockWithItem(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);
        blockWithItem(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
