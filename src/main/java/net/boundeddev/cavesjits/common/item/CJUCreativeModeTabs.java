package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJitsUnbound;
import net.boundeddev.cavesjits.common.block.CaveMineralBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CJUCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CavesJitsUnbound.MOD_ID);

    public static final Supplier<CreativeModeTab> CJ_UNBOUND = CREATIVE_MODE_TAB.register("cj_unbound",
            () -> CreativeModeTab.builder()
            .title(Component.translatable("creativetab.cavesjits.cjunbound"))
            .icon(() -> new ItemStack(CaveMineralItems.BRINECORE_SHARD.get()))
            .displayItems((parameters, output) -> {
                // ITEMS
                output.accept(CaveMineralItems.BRINECORE_SHARD);
                output.accept(CaveMineralItems.TIDE_CRYSTAL);
                output.accept(CaveMineralItems.RUBY);
                output.accept(CaveMineralItems.RAW_DARKSTEEL);
                output.accept(CaveMineralItems.DARKSTEEL_INGOT);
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
                output.accept(CJUTools.TIDE_CRYSTAL_SHOVEL);
                output.accept(CJUTools.TIDE_CRYSTAL_PICKAXE);
                output.accept(CJUTools.TIDE_CRYSTAL_AXE);
                output.accept(CJUTools.TIDE_CRYSTAL_HOE);
                output.accept(CJUTools.TIDE_CRYSTAL_SWORD);

                output.accept(CJUTools.DARKSTEEL_SWORD);
                output.accept(CJUTools.DARKSTEEL_PICKAXE);
                output.accept(CJUTools.DARKSTEEL_AXE);
                output.accept(CJUTools.DARKSTEEL_HOE);
                output.accept(CJUTools.DARKSTEEL_SWORD);

                output.accept(CJUTools.EMERALD_SHOVEL);
                output.accept(CJUTools.EMERALD_PICKAXE);
                output.accept(CJUTools.EMERALD_AXE);
                output.accept(CJUTools.EMERALD_HOE);
                output.accept(CJUTools.EMERALD_SWORD);

                output.accept(CJUTools.AMETHYST_SHOVEL);
                output.accept(CJUTools.AMETHYST_PICKAXE);
                output.accept(CJUTools.AMETHYST_AXE);
                output.accept(CJUTools.AMETHYST_HOE);
                output.accept(CJUTools.AMETHYST_SWORD);

                output.accept(CJUTools.RUBY_SHOVEL);
                output.accept(CJUTools.RUBY_PICKAXE);
                output.accept(CJUTools.RUBY_AXE);
                output.accept(CJUTools.RUBY_HOE);
                output.accept(CJUTools.RUBY_SWORD);

                output.accept(CJUTools.LUMINITE_SHOVEL);
                output.accept(CJUTools.LUMINITE_PICKAXE);
                output.accept(CJUTools.LUMINITE_AXE);
                output.accept(CJUTools.LUMINITE_HOE);
                output.accept(CJUTools.LUMINITE_SWORD);

                output.accept(CJUTools.BRINECORE_SHOVEL);
                output.accept(CJUTools.BRINECORE_PICKAXE);
                output.accept(CJUTools.BRINECORE_AXE);
                output.accept(CJUTools.BRINECORE_HOE);
                output.accept(CJUTools.BRINECORE_SWORD);
            }).build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
