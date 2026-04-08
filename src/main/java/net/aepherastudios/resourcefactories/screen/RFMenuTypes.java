package net.aepherastudios.resourcefactories.screen;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.screen.menu.coal_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.copper_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.debris_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.diamond_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.emerald_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.gold_factory.*;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RFMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ResourceFactories.MOD_ID);



    public static final DeferredHolder<MenuType<?>, MenuType<WoodenCoalFactoryMenu>> WOODEN_COAL_FACTORY_MENU =
            registerMenuType("wooden_coal_factory_menu", WoodenCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperCoalFactoryMenu>> COPPER_COAL_FACTORY_MENU =
            registerMenuType("copper_coal_factory_menu", CopperCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronCoalFactoryMenu>> IRON_COAL_FACTORY_MENU =
            registerMenuType("iron_coal_factory_menu", IronCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenCoalFactoryMenu>> GOLDEN_COAL_FACTORY_MENU =
            registerMenuType("golden_coal_factory_menu", GoldenCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldCoalFactoryMenu>> EMERALD_COAL_FACTORY_MENU =
            registerMenuType("emerald_coal_factory_menu", EmeraldCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondCoalFactoryMenu>> DIAMOND_COAL_FACTORY_MENU =
            registerMenuType("diamond_coal_factory_menu", DiamondCoalFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteCoalFactoryMenu>> NETHERITE_COAL_FACTORY_MENU =
            registerMenuType("netherite_coal_factory_menu", NetheriteCoalFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenCopperFactoryMenu>> WOODEN_COPPER_FACTORY_MENU =
            registerMenuType("wooden_copper_factory_menu", WoodenCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperCopperFactoryMenu>> COPPER_COPPER_FACTORY_MENU =
            registerMenuType("copper_copper_factory_menu", CopperCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronCopperFactoryMenu>> IRON_COPPER_FACTORY_MENU =
            registerMenuType("iron_copper_factory_menu", IronCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenCopperFactoryMenu>> GOLDEN_COPPER_FACTORY_MENU =
            registerMenuType("golden_copper_factory_menu", GoldenCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldCopperFactoryMenu>> EMERALD_COPPER_FACTORY_MENU =
            registerMenuType("emerald_copper_factory_menu", EmeraldCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondCopperFactoryMenu>> DIAMOND_COPPER_FACTORY_MENU =
            registerMenuType("diamond_copper_factory_menu", DiamondCopperFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteCopperFactoryMenu>> NETHERITE_COPPER_FACTORY_MENU =
            registerMenuType("netherite_copper_factory_menu", NetheriteCopperFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenIronFactoryMenu>> WOODEN_IRON_FACTORY_MENU =
            registerMenuType("wooden_iron_factory_menu", WoodenIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperIronFactoryMenu>> COPPER_IRON_FACTORY_MENU =
            registerMenuType("copper_iron_factory_menu", CopperIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronIronFactoryMenu>> IRON_IRON_FACTORY_MENU =
            registerMenuType("iron_iron_factory_menu", IronIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenIronFactoryMenu>> GOLDEN_IRON_FACTORY_MENU =
            registerMenuType("golden_iron_factory_menu", GoldenIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldIronFactoryMenu>> EMERALD_IRON_FACTORY_MENU =
            registerMenuType("emerald_iron_factory_menu", EmeraldIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondIronFactoryMenu>> DIAMOND_IRON_FACTORY_MENU =
            registerMenuType("diamond_iron_factory_menu", DiamondIronFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteIronFactoryMenu>> NETHERITE_IRON_FACTORY_MENU =
            registerMenuType("netherite_iron_factory_menu", NetheriteIronFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenGoldFactoryMenu>> WOODEN_GOLD_FACTORY_MENU =
            registerMenuType("wooden_gold_factory_menu", WoodenGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperGoldFactoryMenu>> COPPER_GOLD_FACTORY_MENU =
            registerMenuType("copper_gold_factory_menu", CopperGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronGoldFactoryMenu>> IRON_GOLD_FACTORY_MENU =
            registerMenuType("iron_gold_factory_menu", IronGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenGoldFactoryMenu>> GOLDEN_GOLD_FACTORY_MENU =
            registerMenuType("golden_gold_factory_menu", GoldenGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldGoldFactoryMenu>> EMERALD_GOLD_FACTORY_MENU =
            registerMenuType("emerald_gold_factory_menu", EmeraldGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondGoldFactoryMenu>> DIAMOND_GOLD_FACTORY_MENU =
            registerMenuType("diamond_gold_factory_menu", DiamondGoldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteGoldFactoryMenu>> NETHERITE_GOLD_FACTORY_MENU =
            registerMenuType("netherite_gold_factory_menu", NetheriteGoldFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenEmeraldFactoryMenu>> WOODEN_EMERALD_FACTORY_MENU =
            registerMenuType("wooden_emerald_factory_menu", WoodenEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperEmeraldFactoryMenu>> COPPER_EMERALD_FACTORY_MENU =
            registerMenuType("copper_emerald_factory_menu", CopperEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronEmeraldFactoryMenu>> IRON_EMERALD_FACTORY_MENU =
            registerMenuType("iron_emerald_factory_menu", IronEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenEmeraldFactoryMenu>> GOLDEN_EMERALD_FACTORY_MENU =
            registerMenuType("golden_emerald_factory_menu", GoldenEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldEmeraldFactoryMenu>> EMERALD_EMERALD_FACTORY_MENU =
            registerMenuType("emerald_emerald_factory_menu", EmeraldEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondEmeraldFactoryMenu>> DIAMOND_EMERALD_FACTORY_MENU =
            registerMenuType("diamond_emerald_factory_menu", DiamondEmeraldFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteEmeraldFactoryMenu>> NETHERITE_EMERALD_FACTORY_MENU =
            registerMenuType("netherite_emerald_factory_menu", NetheriteEmeraldFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenDiamondFactoryMenu>> WOODEN_DIAMOND_FACTORY_MENU =
            registerMenuType("wooden_diamond_factory_menu", WoodenDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperDiamondFactoryMenu>> COPPER_DIAMOND_FACTORY_MENU =
            registerMenuType("copper_diamond_factory_menu", CopperDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronDiamondFactoryMenu>> IRON_DIAMOND_FACTORY_MENU =
            registerMenuType("iron_diamond_factory_menu", IronDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenDiamondFactoryMenu>> GOLDEN_DIAMOND_FACTORY_MENU =
            registerMenuType("golden_diamond_factory_menu", GoldenDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldDiamondFactoryMenu>> EMERALD_DIAMOND_FACTORY_MENU =
            registerMenuType("emerald_diamond_factory_menu", EmeraldDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondDiamondFactoryMenu>> DIAMOND_DIAMOND_FACTORY_MENU =
            registerMenuType("diamond_diamond_factory_menu", DiamondDiamondFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteDiamondFactoryMenu>> NETHERITE_DIAMOND_FACTORY_MENU =
            registerMenuType("netherite_diamond_factory_menu", NetheriteDiamondFactoryMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<WoodenDebrisFactoryMenu>> WOODEN_DEBRIS_FACTORY_MENU =
            registerMenuType("wooden_debris_factory_menu", WoodenDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<CopperDebrisFactoryMenu>> COPPER_DEBRIS_FACTORY_MENU =
            registerMenuType("copper_debris_factory_menu", CopperDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<IronDebrisFactoryMenu>> IRON_DEBRIS_FACTORY_MENU =
            registerMenuType("iron_debris_factory_menu", IronDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<GoldenDebrisFactoryMenu>> GOLDEN_DEBRIS_FACTORY_MENU =
            registerMenuType("golden_debris_factory_menu", GoldenDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<EmeraldDebrisFactoryMenu>> EMERALD_DEBRIS_FACTORY_MENU =
            registerMenuType("emerald_debris_factory_menu", EmeraldDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<DiamondDebrisFactoryMenu>> DIAMOND_DEBRIS_FACTORY_MENU =
            registerMenuType("diamond_debris_factory_menu", DiamondDebrisFactoryMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<NetheriteDebrisFactoryMenu>> NETHERITE_DEBRIS_FACTORY_MENU =
            registerMenuType("netherite_debris_factory_menu", NetheriteDebrisFactoryMenu::new);

    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name,
                                                                                                               IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
