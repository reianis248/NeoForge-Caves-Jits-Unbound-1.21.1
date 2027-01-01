package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CJCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CavesJits.MOD_ID);

    public static final Supplier<CreativeModeTab> CAVESJITS = CREATIVE_MODE_TAB.register("cavesjits",
            () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cavesjits"))
            .icon(() -> new ItemStack(CaveMineralItems.BRINECORE_SHARD.get()))
            .displayItems((parameters, output) -> {
                // ITEMS
                output.accept(CaveMineralItems.BRINECORE_SHARD);
                output.accept(CaveMineralItems.TIDE_CRYSTAL);
                output.accept(CaveMineralItems.RUBY);
                output.accept(CaveMineralItems.RAW_DARKSTEEL);
                output.accept(CaveMineralItems.DARKSTEEL_INGOT);
                output.accept(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD);
                output.accept(CaveMineralItems.LUMINITE_SHARD);

                // NATURAL BLOCKS
                output.accept(CaveMineralBlocks.RED_OXIDE_CRYSTAL_BLOCK);
                output.accept(CaveMineralBlocks.SALT_CRYSTAL_BLOCK);

                // ORES
                output.accept(CaveMineralBlocks.BRINECORE);
                output.accept(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
                output.accept(CaveMineralBlocks.RUBY_ORE);
                output.accept(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);
                output.accept(CaveMineralBlocks.BURIED_LUMINITE_ORE);

                // UTILS


                // TOOLS
                output.accept(CJTools.TIDE_CRYSTAL_SHOVEL);
                output.accept(CJTools.TIDE_CRYSTAL_PICKAXE);
                output.accept(CJTools.TIDE_CRYSTAL_AXE);
                output.accept(CJTools.TIDE_CRYSTAL_HOE);
                output.accept(CJTools.TIDE_CRYSTAL_SWORD);

                output.accept(CJTools.DARKSTEEL_SWORD);
                output.accept(CJTools.DARKSTEEL_PICKAXE);
                output.accept(CJTools.DARKSTEEL_AXE);
                output.accept(CJTools.DARKSTEEL_HOE);
                output.accept(CJTools.DARKSTEEL_SWORD);

                output.accept(CJTools.EMERALD_SHOVEL);
                output.accept(CJTools.EMERALD_PICKAXE);
                output.accept(CJTools.EMERALD_AXE);
                output.accept(CJTools.EMERALD_HOE);
                output.accept(CJTools.EMERALD_SWORD);

                output.accept(CJTools.AMETHYST_SHOVEL);
                output.accept(CJTools.AMETHYST_PICKAXE);
                output.accept(CJTools.AMETHYST_AXE);
                output.accept(CJTools.AMETHYST_HOE);
                output.accept(CJTools.AMETHYST_SWORD);

                output.accept(CJTools.RUBY_SHOVEL);
                output.accept(CJTools.RUBY_PICKAXE);
                output.accept(CJTools.RUBY_AXE);
                output.accept(CJTools.RUBY_HOE);
                output.accept(CJTools.RUBY_SWORD);

                output.accept(CJTools.RED_OXIDE_SHOVEL);
                output.accept(CJTools.RED_OXIDE_PICKAXE);
                output.accept(CJTools.RED_OXIDE_AXE);
                output.accept(CJTools.RED_OXIDE_HOE);
                output.accept(CJTools.RED_OXIDE_SWORD);

                output.accept(CJTools.LUMINITE_SHOVEL);
                output.accept(CJTools.LUMINITE_PICKAXE);
                output.accept(CJTools.LUMINITE_AXE);
                output.accept(CJTools.LUMINITE_HOE);
                output.accept(CJTools.LUMINITE_SWORD);

                output.accept(CJTools.BRINECORE_SHOVEL);
                output.accept(CJTools.BRINECORE_PICKAXE);
                output.accept(CJTools.BRINECORE_AXE);
                output.accept(CJTools.BRINECORE_HOE);
                output.accept(CJTools.BRINECORE_SWORD);
            }).build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
