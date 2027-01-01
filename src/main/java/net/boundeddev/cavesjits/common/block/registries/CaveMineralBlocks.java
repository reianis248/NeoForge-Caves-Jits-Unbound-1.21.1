package net.boundeddev.cavesjits.common.block.registries;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CaveMineralBlocks {
    public static final DeferredRegister.Blocks MINERALBLOCK = DeferredRegister.createBlocks(CavesJits.MOD_ID);

    public static final DeferredBlock<Block> BRINECORE = registerMineralBlock(
            "brinecore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.BONE_BLOCK)
                    .strength(3.7F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_YELLOW)));

    public static final DeferredBlock<Block> TIDE_CRYSTAL_ORE = registerMineralBlock(
            "tide_crystal_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(3.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> RUBY_ORE = registerMineralBlock(
            "ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(3.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.STONE)));

    public static final DeferredBlock<Block> MUDDY_DARKSTEEL_ORE = registerMineralBlock(
            "muddy_darksteel_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.PACKED_MUD)
                    .strength(4.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_BROWN)));

    public static final DeferredBlock<Block> BURIED_LUMINITE_ORE = registerMineralBlock(
            "buried_luminite_ore",
            () -> new Block(DropExperienceBlock.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(5.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.SAND)));
    public static final DeferredBlock<Block> MUDDY_LUMINITE_ORE = registerMineralBlock(
            "muddy_luminite_ore",
            () -> new Block(DropExperienceBlock.Properties.of()
                    .sound(SoundType.PACKED_MUD)
                    .strength(5.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_BROWN)));

    public static final DeferredBlock<Block> RED_OXIDE_CRYSTAL_BLOCK = registerMineralBlock(
            "red_oxide_crystal_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST)
                    .strength(3.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_RED)
                    .lightLevel(state -> 5)));
    public static final DeferredBlock<Block> SALT_CRYSTAL_BLOCK = registerMineralBlock(
            "salt_crystal_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .strength(3.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.TERRACOTTA_WHITE)));

    public static final DeferredBlock<Block> LEAD_ORE = registerMineralBlock(
            "lead_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(2.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerMineralBlock(
            "deepslate_lead_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(2.56F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> MARBLE_LEAD_ORE = registerMineralBlock(
            "marble_lead_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .strength(2.0F)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.STONE)));



    private static <T extends Block> DeferredBlock<T> registerMineralBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = MINERALBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CaveMineralItems.MINERAL.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        MINERALBLOCK.register(eventBus);
    }
}
