package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJits;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CJTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CavesJits.MOD_ID);

    public static final DeferredItem<SwordItem> BRINECORE_SWORD = ITEMS.register("brinecore_sword",
            () -> new SwordItem(CJToolTiers.BRINECORE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.BRINECORE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> BRINECORE_AXE = ITEMS.register("brinecore_axe",
            () -> new AxeItem(CJToolTiers.BRINECORE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.BRINECORE, 10F, 0.95f))));
    public static final DeferredItem<PickaxeItem> BRINECORE_PICKAXE = ITEMS.register("brinecore_pickaxe",
            () -> new PickaxeItem(CJToolTiers.BRINECORE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.BRINECORE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> BRINECORE_SHOVEL = ITEMS.register("brinecore_shovel",
            () -> new ShovelItem(CJToolTiers.BRINECORE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.BRINECORE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> BRINECORE_HOE = ITEMS.register("brinecore_hoe",
            () -> new HoeItem(CJToolTiers.BRINECORE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolTiers.BRINECORE, 1F, 4.3f))));


    public static final DeferredItem<SwordItem> TIDE_CRYSTAL_SWORD = ITEMS.register("tide_crystal_sword",
            () -> new SwordItem(CJToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.TIDE_CRYSTAL, 6, 1.7f))));
    public static final DeferredItem<AxeItem> TIDE_CRYSTAL_AXE = ITEMS.register("tide_crystal_axe",
            () -> new AxeItem(CJToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.TIDE_CRYSTAL, 8F, 1f))));
    public static final DeferredItem<PickaxeItem> TIDE_CRYSTAL_PICKAXE = ITEMS.register("tide_crystal_pickaxe",
            () -> new PickaxeItem(CJToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.TIDE_CRYSTAL, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> TIDE_CRYSTAL_SHOVEL = ITEMS.register("tide_crystal_shovel",
            () -> new ShovelItem(CJToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.TIDE_CRYSTAL, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> TIDE_CRYSTAL_HOE = ITEMS.register("tide_crystal_hoe",
            () -> new HoeItem(CJToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolTiers.TIDE_CRYSTAL, 1F, 4.2f))));


    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> new SwordItem(CJToolTiers.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.RUBY, 7, 1.6f))));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> new AxeItem(CJToolTiers.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.RUBY, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> new PickaxeItem(CJToolTiers.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.RUBY, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> new ShovelItem(CJToolTiers.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.RUBY, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> new HoeItem(CJToolTiers.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolTiers.RUBY, 0F, 4f))));


    public static final DeferredItem<SwordItem> AMETHYST_SWORD = ITEMS.register("amethyst_sword",
            () -> new SwordItem(CJToolTiers.AMETHYST, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.AMETHYST, 7, 1.8f))));
    public static final DeferredItem<AxeItem> AMETHYST_AXE = ITEMS.register("amethyst_axe",
            () -> new AxeItem(CJToolTiers.AMETHYST, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.AMETHYST, 8F, 1.05f))));
    public static final DeferredItem<PickaxeItem> AMETHYST_PICKAXE = ITEMS.register("amethyst_pickaxe",
            () -> new PickaxeItem(CJToolTiers.AMETHYST, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.AMETHYST, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> AMETHYST_SHOVEL = ITEMS.register("amethyst_shovel",
            () -> new ShovelItem(CJToolTiers.AMETHYST, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.AMETHYST, 5F, 1.15f))));
    public static final DeferredItem<HoeItem> AMETHYST_HOE = ITEMS.register("amethyst_hoe",
            () -> new HoeItem(CJToolTiers.AMETHYST, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolTiers.AMETHYST, 0F, 4.5f))));


    public static final DeferredItem<SwordItem> EMERALD_SWORD = ITEMS.register("emerald_sword",
            () -> new SwordItem(CJToolTiers.EMERALD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.EMERALD, 7, 1.6f))));
    public static final DeferredItem<AxeItem> EMERALD_AXE = ITEMS.register("emerald_axe",
            () -> new AxeItem(CJToolTiers.EMERALD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.EMERALD, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> EMERALD_PICKAXE = ITEMS.register("emerald_pickaxe",
            () -> new PickaxeItem(CJToolTiers.EMERALD, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.EMERALD, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> EMERALD_SHOVEL = ITEMS.register("emerald_shovel",
            () -> new ShovelItem(CJToolTiers.EMERALD, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.EMERALD, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> EMERALD_HOE = ITEMS.register("emerald_hoe",
            () -> new HoeItem(CJToolTiers.EMERALD, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJToolTiers.EMERALD, 0F, 4f))));


    public static final DeferredItem<SwordItem> LUMINITE_SWORD = ITEMS.register("luminite_sword",
            () -> new SwordItem(CJToolTiers.LUMINITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJToolTiers.LUMINITE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> LUMINITE_AXE = ITEMS.register("luminite_axe",
            () -> new AxeItem(CJToolTiers.LUMINITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJToolTiers.LUMINITE, 10F, 1f))));
    public static final DeferredItem<PickaxeItem> LUMINITE_PICKAXE = ITEMS.register("luminite_pickaxe",
            () -> new PickaxeItem(CJToolTiers.LUMINITE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJToolTiers.LUMINITE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> LUMINITE_SHOVEL = ITEMS.register("luminite_shovel",
            () -> new ShovelItem(CJToolTiers.LUMINITE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJToolTiers.LUMINITE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> LUMINITE_HOE = ITEMS.register(
            "luminite_hoe",
            () -> new HoeItem(CJToolTiers.LUMINITE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(
                            CJToolTiers.LUMINITE,
                            1F,
                            4f))));


    public static final DeferredItem<SwordItem> DARKSTEEL_SWORD = ITEMS.register(
            "darksteel_sword",
            () -> new SwordItem(CJToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(
                            CJToolTiers.DARKSTEEL,
                            6,
                            1.6f))));
    public static final DeferredItem<AxeItem> DARKSTEEL_AXE = ITEMS.register(
            "darksteel_axe",
            () -> new AxeItem(CJToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(
                            CJToolTiers.DARKSTEEL,
                            8F,
                            1f))));
    public static final DeferredItem<PickaxeItem> DARKSTEEL_PICKAXE = ITEMS.register(
            "darksteel_pickaxe",
            () -> new PickaxeItem(CJToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(
                            CJToolTiers.DARKSTEEL,
                            4F, 1.2f))));
    public static final DeferredItem<ShovelItem> DARKSTEEL_SHOVEL = ITEMS.register(
            "darksteel_shovel",
            () -> new ShovelItem(CJToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(
                            CJToolTiers.DARKSTEEL,
                            4F,
                            1.1f))));
    public static final DeferredItem<HoeItem> DARKSTEEL_HOE = ITEMS.register(
            "darksteel_hoe",
            () -> new HoeItem(CJToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(
                            CJToolTiers.DARKSTEEL,
                            0F,
                            4f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
