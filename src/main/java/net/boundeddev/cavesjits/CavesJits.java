package net.boundeddev.cavesjits;

import net.boundeddev.cavesjits.common.block.registries.CJBuildingBlocks;
import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.block.registries.CaveStoneBlocks;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.boundeddev.cavesjits.common.item.CJCreativeModeTabs;
import net.boundeddev.cavesjits.common.item.CJTools;
import net.boundeddev.cavesjits.common.world.feature.JitFeatures;
import net.boundeddev.cavesjits.common.worldgen.CJRegion;
import net.boundeddev.cavesjits.common.worldgen.CJSurfaceRules;
import net.minecraft.resources.ResourceLocation;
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
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager; // Added TerraBlender dependency entry import

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CavesJits.MOD_ID)
public class CavesJits {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "cavesjits";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CavesJits(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        CaveMineralItems.register(modEventBus);
        CJTools.register(modEventBus);

        CaveMineralBlocks.register(modEventBus);
        CaveStoneBlocks.register(modEventBus);
        CJBuildingBlocks.register(modEventBus);

        CJCreativeModeTabs.register(modEventBus);
        JitFeatures.FEATURES.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Regions.register(new CJRegion(
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "overworld"), 2
            ));

            SurfaceRuleManager.addSurfaceRules(
                    SurfaceRuleManager.RuleCategory.OVERWORLD,
                    MOD_ID,
                    CJSurfaceRules.makeRules()
            );
        });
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
            event.accept(CJTools.TIDE_CRYSTAL_SHOVEL);
            event.accept(CJTools.TIDE_CRYSTAL_PICKAXE);
            event.accept(CJTools.TIDE_CRYSTAL_AXE);
            event.accept(CJTools.TIDE_CRYSTAL_HOE);

            event.accept(CJTools.DARKSTEEL_SHOVEL);
            event.accept(CJTools.DARKSTEEL_PICKAXE);
            event.accept(CJTools.DARKSTEEL_AXE);
            event.accept(CJTools.DARKSTEEL_HOE);

            event.accept(CJTools.EMERALD_SHOVEL);
            event.accept(CJTools.EMERALD_PICKAXE);
            event.accept(CJTools.EMERALD_AXE);
            event.accept(CJTools.EMERALD_HOE);

            event.accept(CJTools.AMETHYST_SHOVEL);
            event.accept(CJTools.AMETHYST_PICKAXE);
            event.accept(CJTools.AMETHYST_AXE);
            event.accept(CJTools.AMETHYST_HOE);

            event.accept(CJTools.RUBY_SHOVEL);
            event.accept(CJTools.RUBY_PICKAXE);
            event.accept(CJTools.RUBY_AXE);
            event.accept(CJTools.RUBY_HOE);

            event.accept(CJTools.LUMINITE_SHOVEL);
            event.accept(CJTools.LUMINITE_PICKAXE);
            event.accept(CJTools.LUMINITE_AXE);
            event.accept(CJTools.LUMINITE_HOE);

            event.accept(CJTools.BRINECORE_SHOVEL);
            event.accept(CJTools.BRINECORE_PICKAXE);
            event.accept(CJTools.BRINECORE_AXE);
            event.accept(CJTools.BRINECORE_HOE);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(CJTools.TIDE_CRYSTAL_SWORD);
            event.accept(CJTools.DARKSTEEL_SWORD);
            event.accept(CJTools.EMERALD_SWORD);
            event.accept(CJTools.AMETHYST_SWORD);
            event.accept(CJTools.RUBY_SWORD);
            event.accept(CJTools.LUMINITE_SWORD);
            event.accept(CJTools.BRINECORE_SWORD);

            event.accept(CJTools.TIDE_CRYSTAL_AXE);
            event.accept(CJTools.DARKSTEEL_AXE);
            event.accept(CJTools.EMERALD_AXE);
            event.accept(CJTools.AMETHYST_AXE);
            event.accept(CJTools.RUBY_AXE);
            event.accept(CJTools.LUMINITE_AXE);
            event.accept(CJTools.BRINECORE_AXE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = CavesJits.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {

        }
    }
}
