package net.dunecreations.cavesjits.datagen;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.dunecreations.cavesjits.block.CaveMineralBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class CJUBlockStateProvider extends BlockStateProvider {
    public CJUBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CavesJitsUnbound.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(CaveMineralBlocks.BRINECORE);
        blockWithItem(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
        blockWithItem(CaveMineralBlocks.RUBY_ORE);
        blockWithItem(CaveMineralBlocks.BURIED_LUMINITE_ORE);
        blockWithItem(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
