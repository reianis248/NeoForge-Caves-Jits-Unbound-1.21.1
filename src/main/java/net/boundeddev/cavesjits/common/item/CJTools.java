package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJits;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CJTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CavesJits.MOD_ID);

    public static final DeferredItem<SwordItem> BRINECORE_SWORD = ITEMS.register(
            "brinecore_sword",
            () -> new SwordItem(CJToolMaterials.BRINECORE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.BRINECORE, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> BRINECORE_AXE = ITEMS.register(
            "brinecore_axe",
            () -> new AxeItem(CJToolMaterials.BRINECORE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.BRINECORE, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> BRINECORE_PICKAXE = ITEMS.register(
            "brinecore_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.BRINECORE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.BRINECORE, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> BRINECORE_SHOVEL = ITEMS.register(
            "brinecore_shovel",
            () -> new ShovelItem(CJToolMaterials.BRINECORE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.BRINECORE, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> BRINECORE_HOE = ITEMS.register(
            "brinecore_hoe",
            () -> new HoeItem(CJToolMaterials.BRINECORE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.BRINECORE, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> TIDE_CRYSTAL_SWORD = ITEMS.register(
            "tide_crystal_sword",
            () -> new SwordItem(CJToolMaterials.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.TIDE_CRYSTAL, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> TIDE_CRYSTAL_AXE = ITEMS.register(
            "tide_crystal_axe",
            () -> new AxeItem(CJToolMaterials.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.TIDE_CRYSTAL, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> TIDE_CRYSTAL_PICKAXE = ITEMS.register(
            "tide_crystal_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.TIDE_CRYSTAL, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> TIDE_CRYSTAL_SHOVEL = ITEMS.register(
            "tide_crystal_shovel",
            () -> new ShovelItem(CJToolMaterials.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.TIDE_CRYSTAL, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> TIDE_CRYSTAL_HOE = ITEMS.register(
            "tide_crystal_hoe",
            () -> new HoeItem(CJToolMaterials.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.TIDE_CRYSTAL, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register(
            "ruby_sword",
            () -> new SwordItem(CJToolMaterials.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.RUBY, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register(
            "ruby_axe",
            () -> new AxeItem(CJToolMaterials.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.RUBY, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register(
            "ruby_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.RUBY, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register(
            "ruby_shovel",
            () -> new ShovelItem(CJToolMaterials.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.RUBY, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register(
            "ruby_hoe",
            () -> new HoeItem(CJToolMaterials.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.RUBY, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> AMETHYST_SWORD = ITEMS.register(
            "amethyst_sword",
            () -> new SwordItem(CJToolMaterials.AMETHYST, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.AMETHYST, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> AMETHYST_AXE = ITEMS.register(
            "amethyst_axe",
            () -> new AxeItem(CJToolMaterials.AMETHYST, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.AMETHYST, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> AMETHYST_PICKAXE = ITEMS.register(
            "amethyst_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.AMETHYST, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.AMETHYST, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> AMETHYST_SHOVEL = ITEMS.register(
            "amethyst_shovel",
            () -> new ShovelItem(CJToolMaterials.AMETHYST, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.AMETHYST, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> AMETHYST_HOE = ITEMS.register(
            "amethyst_hoe",
            () -> new HoeItem(CJToolMaterials.AMETHYST, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.AMETHYST, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> EMERALD_SWORD = ITEMS.register(
            "emerald_sword",
            () -> new SwordItem(CJToolMaterials.EMERALD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.EMERALD, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> EMERALD_AXE = ITEMS.register(
            "emerald_axe",
            () -> new AxeItem(CJToolMaterials.EMERALD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.EMERALD, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> EMERALD_PICKAXE = ITEMS.register(
            "emerald_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.EMERALD, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.EMERALD, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> EMERALD_SHOVEL = ITEMS.register(
            "emerald_shovel",
            () -> new ShovelItem(CJToolMaterials.EMERALD, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.EMERALD, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> EMERALD_HOE = ITEMS.register(
            "emerald_hoe",
            () -> new HoeItem(CJToolMaterials.EMERALD, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.EMERALD, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> LUMINITE_SWORD = ITEMS.register(
            "luminite_sword",
            () -> new SwordItem(CJToolMaterials.LUMINITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.LUMINITE, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> LUMINITE_AXE = ITEMS.register(
            "luminite_axe",
            () -> new AxeItem(CJToolMaterials.LUMINITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.LUMINITE, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> LUMINITE_PICKAXE = ITEMS.register(
            "luminite_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.LUMINITE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.LUMINITE, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> LUMINITE_SHOVEL = ITEMS.register(
            "luminite_shovel",
            () -> new ShovelItem(CJToolMaterials.LUMINITE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.LUMINITE, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> LUMINITE_HOE = ITEMS.register(
            "luminite_hoe",
            () -> new HoeItem(CJToolMaterials.LUMINITE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.LUMINITE, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> DARKSTEEL_SWORD = ITEMS.register(
            "darksteel_sword",
            () -> new SwordItem(CJToolMaterials.DARKSTEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.DARKSTEEL, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> DARKSTEEL_AXE = ITEMS.register(
            "darksteel_axe",
            () -> new AxeItem(CJToolMaterials.DARKSTEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.DARKSTEEL, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> DARKSTEEL_PICKAXE = ITEMS.register(
            "darksteel_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.DARKSTEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.DARKSTEEL, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> DARKSTEEL_SHOVEL = ITEMS.register(
            "darksteel_shovel",
            () -> new ShovelItem(CJToolMaterials.DARKSTEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.DARKSTEEL, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> DARKSTEEL_HOE = ITEMS.register(
            "darksteel_hoe",
            () -> new HoeItem(CJToolMaterials.DARKSTEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.DARKSTEEL, -1.0f, -2.0f))));


    public static final DeferredItem<SwordItem> RED_OXIDE_SWORD = ITEMS.register(
            "red_oxide_sword",
            () -> new SwordItem(CJToolMaterials.RED_OXIDE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolMaterials.RED_OXIDE, 3.0f, -2.4f))));
    public static final DeferredItem<AxeItem> RED_OXIDE_AXE = ITEMS.register(
            "red_oxide_axe",
            () -> new AxeItem(CJToolMaterials.RED_OXIDE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolMaterials.RED_OXIDE, 7.0f, -3.2f))));
    public static final DeferredItem<PickaxeItem> RED_OXIDE_PICKAXE = ITEMS.register(
            "red_oxide_pickaxe",
            () -> new PickaxeItem(CJToolMaterials.RED_OXIDE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolMaterials.RED_OXIDE, 1.0f, -2.8f))));
    public static final DeferredItem<ShovelItem> RED_OXIDE_SHOVEL = ITEMS.register(
            "red_oxide_shovel",
            () -> new ShovelItem(CJToolMaterials.RED_OXIDE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolMaterials.RED_OXIDE, 1.5f, -3.0f))));
    public static final DeferredItem<HoeItem> RED_OXIDE_HOE = ITEMS.register(
            "red_oxide_hoe",
            () -> new HoeItem(CJToolMaterials.RED_OXIDE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolMaterials.RED_OXIDE, -1.0f, -2.0f))));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}