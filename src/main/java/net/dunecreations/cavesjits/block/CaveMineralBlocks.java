package net.dunecreations.cavesjits.block;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.dunecreations.cavesjits.item.CaveMineralItems;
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
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CavesJitsUnbound.MOD_ID);

    public static final DeferredBlock<Block> BRINECORE = registerBlock("brinecore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.BONE_BLOCK).strength(3.7F).requiresCorrectToolForDrops().mapColor(MapColor.COLOR_YELLOW)));
    public static final DeferredBlock<Block> TIDE_CRYSTAL_ORE = registerBlock("tide_crystal_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).strength(3.0F).requiresCorrectToolForDrops().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> RUBY_ORE = registerBlock("ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).strength(3.0F).requiresCorrectToolForDrops().mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> MUDDY_DARKSTEEL_ORE = registerBlock("muddy_darksteel_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.PACKED_MUD).strength(4.0F).requiresCorrectToolForDrops().mapColor(MapColor.COLOR_BROWN)));
    public static final DeferredBlock<Block> BURIED_LUMINITE_ORE = registerBlock("buried_luminite_ore",
            () -> new Block(DropExperienceBlock.Properties.of()
                    .sound(SoundType.STONE).strength(5.0F).requiresCorrectToolForDrops().mapColor(MapColor.SAND)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CaveMineralItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
