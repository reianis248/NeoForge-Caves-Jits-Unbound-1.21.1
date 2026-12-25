package net.boundeddev.cavesjits.common.block.registries;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.boundeddev.cavesjits.common.block.properties.ModBlockProperties.marbleBlockProperties;
import static net.boundeddev.cavesjits.common.block.properties.ModBlockProperties.redOxideStoneBlockProperties;

public class CaveStoneBlocks {
    public static final DeferredRegister.Blocks STONYBLOCK = DeferredRegister.createBlocks(CavesJits.MOD_ID);

    public static final DeferredBlock<Block> MARBLE = registerStonyBlock(
            "marble",
            () -> new Block(marbleBlockProperties(MapColor.STONE)));
    public static final DeferredBlock<Block> DARK_MARBLE = registerStonyBlock(
            "dark_marble",
            () -> new Block(marbleBlockProperties(MapColor.DEEPSLATE)));
    public static DeferredBlock<Block> RED_OXIDE_STONE = registerStonyBlock(
            "red_oxide_stone",
            () -> new Block(redOxideStoneBlockProperties(MapColor.COLOR_RED)));


    private static <T extends Block> DeferredBlock<T> registerStonyBlock(String name, Supplier<T> block) {
            DeferredBlock<T> toReturn = STONYBLOCK.register(name, block);
            registerBlockItem(name, toReturn);
            return toReturn;
        }

        private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
            CaveMineralItems.MINERAL.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        }

    public static void register(IEventBus eventBus) {
        STONYBLOCK.register(eventBus);
    }
}
