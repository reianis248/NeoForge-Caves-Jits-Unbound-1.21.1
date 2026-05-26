package net.dunecreations.cavesjits.item;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.dunecreations.cavesjits.block.CaveMineralBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CavesJitsUnbound.MOD_ID);

    public static final Supplier<CreativeModeTab> CC_UNBOUND = CREATIVE_MODE_TAB.register("cc_unbound",
            () -> CreativeModeTab.builder()
            .title(Component.translatable("creativetab.cavesjits.ccunbound"))
            .icon(() -> new ItemStack(CaveMineralItems.BRINECORE_SHARD.get()))
            .displayItems((parameters, output) -> {
                // ITEMS
                output.accept(CaveMineralItems.BRINECORE_SHARD);
                output.accept(CaveMineralItems.TIDE_CRYSTAL);
                output.accept(CaveMineralItems.RUBY);
                output.accept(CaveMineralItems.RAW_DARKSTEEL);
                output.accept(CaveMineralItems.DARKSTEEL_INGOT);
                output.accept(CaveMineralItems.LUMINITE_SHARD);

                // ORES
                output.accept(CaveMineralBlocks.BRINECORE);
                output.accept(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
                output.accept(CaveMineralBlocks.RUBY_ORE);
                output.accept(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);
                output.accept(CaveMineralBlocks.BURIED_LUMINITE_ORE);

                // UTILS


                // TOOLS
                output.accept(ModTools.TIDE_CRYSTAL_SHOVEL);
                output.accept(ModTools.TIDE_CRYSTAL_PICKAXE);
                output.accept(ModTools.TIDE_CRYSTAL_AXE);
                output.accept(ModTools.TIDE_CRYSTAL_HOE);
                output.accept(ModTools.TIDE_CRYSTAL_SWORD);

                output.accept(ModTools.DARKSTEEL_SWORD);
                output.accept(ModTools.DARKSTEEL_PICKAXE);
                output.accept(ModTools.DARKSTEEL_AXE);
                output.accept(ModTools.DARKSTEEL_HOE);
                output.accept(ModTools.DARKSTEEL_SWORD);

                output.accept(ModTools.EMERALD_SHOVEL);
                output.accept(ModTools.EMERALD_PICKAXE);
                output.accept(ModTools.EMERALD_AXE);
                output.accept(ModTools.EMERALD_HOE);
                output.accept(ModTools.EMERALD_SWORD);

                output.accept(ModTools.AMETHYST_SHOVEL);
                output.accept(ModTools.AMETHYST_PICKAXE);
                output.accept(ModTools.AMETHYST_AXE);
                output.accept(ModTools.AMETHYST_HOE);
                output.accept(ModTools.AMETHYST_SWORD);

                output.accept(ModTools.RUBY_SHOVEL);
                output.accept(ModTools.RUBY_PICKAXE);
                output.accept(ModTools.RUBY_AXE);
                output.accept(ModTools.RUBY_HOE);
                output.accept(ModTools.RUBY_SWORD);

                output.accept(ModTools.LUMINITE_SHOVEL);
                output.accept(ModTools.LUMINITE_PICKAXE);
                output.accept(ModTools.LUMINITE_AXE);
                output.accept(ModTools.LUMINITE_HOE);
                output.accept(ModTools.LUMINITE_SWORD);

                output.accept(ModTools.BRINECORE_SHOVEL);
                output.accept(ModTools.BRINECORE_PICKAXE);
                output.accept(ModTools.BRINECORE_AXE);
                output.accept(ModTools.BRINECORE_HOE);
                output.accept(ModTools.BRINECORE_SWORD);
            }).build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
