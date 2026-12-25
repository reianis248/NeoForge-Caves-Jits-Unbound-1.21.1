package net.boundeddev.cavesjits.common.block.registries;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.boundeddev.cavesjits.common.block.properties.ModBlockProperties.marbleBlockProperties;

public class CJBuildingBlocks {
    public static final DeferredRegister.Blocks BUILDINGBLOCK = DeferredRegister.createBlocks(CavesJits.MOD_ID);

    public static final DeferredBlock<Block> MARBLE_BRICKS = registerBuildingBlock("marble_bricks",
            () -> new Block(marbleBlockProperties(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> MARBLE_BRICK_STAIRS = registerBuildingBlock("marble_brick_stairs",
            () -> new StairBlock(CJBuildingBlocks.MARBLE_BRICKS.get().defaultBlockState(), marbleBlockProperties(MapColor.STONE)));
    public static final DeferredBlock<SlabBlock> MARBLE_BRICK_SLAB = registerBuildingBlock("marble_brick_slab",
            () -> new SlabBlock(marbleBlockProperties(MapColor.STONE)));


    private static <T extends Block> DeferredBlock<T> registerBuildingBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BUILDINGBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CaveMineralItems.MINERAL.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BUILDINGBLOCK.register(eventBus);
    }
}
