package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJitsUnbound;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CJUTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CavesJitsUnbound.MOD_ID);

// Brinecore
    public static final DeferredItem<SwordItem> BRINECORE_SWORD = ITEMS.register("brinecore_sword",
            () -> new SwordItem(CJUToolTiers.BRINECORE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.BRINECORE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> BRINECORE_AXE = ITEMS.register("brinecore_axe",
            () -> new AxeItem(CJUToolTiers.BRINECORE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.BRINECORE, 10F, 0.95f))));
    public static final DeferredItem<PickaxeItem> BRINECORE_PICKAXE = ITEMS.register("brinecore_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.BRINECORE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.BRINECORE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> BRINECORE_SHOVEL = ITEMS.register("brinecore_shovel",
            () -> new ShovelItem(CJUToolTiers.BRINECORE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.BRINECORE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> BRINECORE_HOE = ITEMS.register("brinecore_hoe",
            () -> new HoeItem(CJUToolTiers.BRINECORE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.BRINECORE, 1F, 4.3f))));

// Tide Crystal
    public static final DeferredItem<SwordItem> TIDE_CRYSTAL_SWORD = ITEMS.register("tide_crystal_sword",
            () -> new SwordItem(CJUToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.TIDE_CRYSTAL, 6, 1.7f))));
    public static final DeferredItem<AxeItem> TIDE_CRYSTAL_AXE = ITEMS.register("tide_crystal_axe",
            () -> new AxeItem(CJUToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.TIDE_CRYSTAL, 8F, 1f))));
    public static final DeferredItem<PickaxeItem> TIDE_CRYSTAL_PICKAXE = ITEMS.register("tide_crystal_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.TIDE_CRYSTAL, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> TIDE_CRYSTAL_SHOVEL = ITEMS.register("tide_crystal_shovel",
            () -> new ShovelItem(CJUToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.TIDE_CRYSTAL, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> TIDE_CRYSTAL_HOE = ITEMS.register("tide_crystal_hoe",
            () -> new HoeItem(CJUToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.TIDE_CRYSTAL, 1F, 4.2f))));

// Ruby
    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> new SwordItem(CJUToolTiers.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.RUBY, 7, 1.6f))));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> new AxeItem(CJUToolTiers.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.RUBY, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.RUBY, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> new ShovelItem(CJUToolTiers.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.RUBY, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> new HoeItem(CJUToolTiers.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.RUBY, 0F, 4f))));

// Amethyst
    public static final DeferredItem<SwordItem> AMETHYST_SWORD = ITEMS.register("amethyst_sword",
            () -> new SwordItem(CJUToolTiers.AMETHYST, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.AMETHYST, 7, 1.8f))));
    public static final DeferredItem<AxeItem> AMETHYST_AXE = ITEMS.register("amethyst_axe",
            () -> new AxeItem(CJUToolTiers.AMETHYST, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.AMETHYST, 8F, 1.05f))));
    public static final DeferredItem<PickaxeItem> AMETHYST_PICKAXE = ITEMS.register("amethyst_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.AMETHYST, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.AMETHYST, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> AMETHYST_SHOVEL = ITEMS.register("amethyst_shovel",
            () -> new ShovelItem(CJUToolTiers.AMETHYST, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.AMETHYST, 5F, 1.15f))));
    public static final DeferredItem<HoeItem> AMETHYST_HOE = ITEMS.register("amethyst_hoe",
            () -> new HoeItem(CJUToolTiers.AMETHYST, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.AMETHYST, 0F, 4.5f))));

// Emerald
    public static final DeferredItem<SwordItem> EMERALD_SWORD = ITEMS.register("emerald_sword",
            () -> new SwordItem(CJUToolTiers.EMERALD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.EMERALD, 7, 1.6f))));
    public static final DeferredItem<AxeItem> EMERALD_AXE = ITEMS.register("emerald_axe",
            () -> new AxeItem(CJUToolTiers.EMERALD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.EMERALD, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> EMERALD_PICKAXE = ITEMS.register("emerald_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.EMERALD, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.EMERALD, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> EMERALD_SHOVEL = ITEMS.register("emerald_shovel",
            () -> new ShovelItem(CJUToolTiers.EMERALD, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.EMERALD, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> EMERALD_HOE = ITEMS.register("emerald_hoe",
            () -> new HoeItem(CJUToolTiers.EMERALD, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.EMERALD, 0F, 4f))));

// Luminite
    public static final DeferredItem<SwordItem> LUMINITE_SWORD = ITEMS.register("luminite_sword",
            () -> new SwordItem(CJUToolTiers.LUMINITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.LUMINITE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> LUMINITE_AXE = ITEMS.register("luminite_axe",
            () -> new AxeItem(CJUToolTiers.LUMINITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.LUMINITE, 10F, 1f))));
    public static final DeferredItem<PickaxeItem> LUMINITE_PICKAXE = ITEMS.register("luminite_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.LUMINITE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.LUMINITE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> LUMINITE_SHOVEL = ITEMS.register("luminite_shovel",
            () -> new ShovelItem(CJUToolTiers.LUMINITE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.LUMINITE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> LUMINITE_HOE = ITEMS.register("luminite_hoe",
            () -> new HoeItem(CJUToolTiers.LUMINITE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.LUMINITE, 1F, 4f))));

// Darksteel
    public static final DeferredItem<SwordItem> DARKSTEEL_SWORD = ITEMS.register("darksteel_sword",
            () -> new SwordItem(CJUToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CJUToolTiers.DARKSTEEL, 6, 1.6f))));
    public static final DeferredItem<AxeItem> DARKSTEEL_AXE = ITEMS.register("darksteel_axe",
            () -> new AxeItem(CJUToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CJUToolTiers.DARKSTEEL, 8F, 1f))));
    public static final DeferredItem<PickaxeItem> DARKSTEEL_PICKAXE = ITEMS.register("darksteel_pickaxe",
            () -> new PickaxeItem(CJUToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CJUToolTiers.DARKSTEEL, 4F, 1.2f))));
    public static final DeferredItem<ShovelItem> DARKSTEEL_SHOVEL = ITEMS.register("darksteel_shovel",
            () -> new ShovelItem(CJUToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CJUToolTiers.DARKSTEEL, 4F, 1.1f))));
    public static final DeferredItem<HoeItem> DARKSTEEL_HOE = ITEMS.register("darksteel_hoe",
            () -> new HoeItem(CJUToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CJUToolTiers.DARKSTEEL, 0F, 4f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
