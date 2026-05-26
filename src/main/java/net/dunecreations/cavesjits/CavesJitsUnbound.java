package net.dunecreations.cavesjits;

import net.dunecreations.cavesjits.block.CaveMineralBlocks;
import net.dunecreations.cavesjits.item.CaveMineralItems;
import net.dunecreations.cavesjits.item.ModCreativeModeTabs;
import net.dunecreations.cavesjits.item.ModTools;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CavesJitsUnbound.MOD_ID)
public class CavesJitsUnbound {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "cavesjits";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CavesJitsUnbound(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);
        CaveMineralItems.register(modEventBus);
        CaveMineralBlocks.register(modEventBus);
        ModTools.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(CaveMineralItems.BRINECORE_SHARD);
            event.accept(CaveMineralItems.TIDE_CRYSTAL);
            event.accept(CaveMineralItems.RUBY);
            event.accept(CaveMineralItems.RAW_DARKSTEEL);
            event.accept(CaveMineralItems.DARKSTEEL_INGOT);
            event.accept(CaveMineralItems.LUMINITE_SHARD);
        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(CaveMineralBlocks.BRINECORE);
            event.accept(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
            event.accept(CaveMineralBlocks.RUBY_ORE);
            event.accept(CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);
            event.accept(CaveMineralBlocks.BURIED_LUMINITE_ORE);
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModTools.TIDE_CRYSTAL_SHOVEL);
            event.accept(ModTools.TIDE_CRYSTAL_PICKAXE);
            event.accept(ModTools.TIDE_CRYSTAL_AXE);
            event.accept(ModTools.TIDE_CRYSTAL_HOE);

            event.accept(ModTools.DARKSTEEL_SWORD);
            event.accept(ModTools.DARKSTEEL_PICKAXE);
            event.accept(ModTools.DARKSTEEL_AXE);
            event.accept(ModTools.DARKSTEEL_HOE);

            event.accept(ModTools.EMERALD_SHOVEL);
            event.accept(ModTools.EMERALD_PICKAXE);
            event.accept(ModTools.EMERALD_AXE);
            event.accept(ModTools.EMERALD_HOE);

            event.accept(ModTools.AMETHYST_SHOVEL);
            event.accept(ModTools.AMETHYST_PICKAXE);
            event.accept(ModTools.AMETHYST_AXE);
            event.accept(ModTools.AMETHYST_HOE);

            event.accept(ModTools.RUBY_SHOVEL);
            event.accept(ModTools.RUBY_PICKAXE);
            event.accept(ModTools.RUBY_AXE);
            event.accept(ModTools.RUBY_HOE);

            event.accept(ModTools.LUMINITE_SHOVEL);
            event.accept(ModTools.LUMINITE_PICKAXE);
            event.accept(ModTools.LUMINITE_AXE);
            event.accept(ModTools.LUMINITE_HOE);

            event.accept(ModTools.BRINECORE_SHOVEL);
            event.accept(ModTools.BRINECORE_PICKAXE);
            event.accept(ModTools.BRINECORE_AXE);
            event.accept(ModTools.BRINECORE_HOE);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModTools.TIDE_CRYSTAL_SWORD);
            event.accept(ModTools.DARKSTEEL_SWORD);
            event.accept(ModTools.EMERALD_SWORD);
            event.accept(ModTools.AMETHYST_SWORD);
            event.accept(ModTools.RUBY_SWORD);
            event.accept(ModTools.LUMINITE_SWORD);
            event.accept(ModTools.BRINECORE_SWORD);

            event.accept(ModTools.TIDE_CRYSTAL_AXE);
            event.accept(ModTools.DARKSTEEL_AXE);
            event.accept(ModTools.EMERALD_AXE);
            event.accept(ModTools.AMETHYST_AXE);
            event.accept(ModTools.RUBY_AXE);
            event.accept(ModTools.LUMINITE_AXE);
            event.accept(ModTools.BRINECORE_AXE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = CavesJitsUnbound.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {

        }
    }
}
