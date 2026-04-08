package net.aepherastudios.resourcefactories;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.block.RFBlocks;
import net.aepherastudios.resourcefactories.item.RFCreativeModeTabs;
import net.aepherastudios.resourcefactories.item.RFItems;
import net.aepherastudios.resourcefactories.screen.RFMenuTypes;
import net.aepherastudios.resourcefactories.screen.client.coal_factory.*;
import net.aepherastudios.resourcefactories.screen.client.copper_factory.*;
import net.aepherastudios.resourcefactories.screen.client.debris_factory.*;
import net.aepherastudios.resourcefactories.screen.client.diamond_factory.*;
import net.aepherastudios.resourcefactories.screen.client.emerald_factory.*;
import net.aepherastudios.resourcefactories.screen.client.gold_factory.*;
import net.aepherastudios.resourcefactories.screen.client.iron_factory.*;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(ResourceFactories.MOD_ID)
public class ResourceFactories {
    public static final String MOD_ID = "resourcefactories";
    public static final Logger LOGGER = LogUtils.getLogger();
    public ResourceFactories(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);


        RFItems.register(modEventBus);
        RFBlocks.register(modEventBus);
        RFBlockEntities.register(modEventBus);
        RFCreativeModeTabs.register(modEventBus);
        RFMenuTypes.register(modEventBus);


        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = ResourceFactories.MOD_ID, value = Dist.CLIENT)
    static class ClientModEvents {
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {

        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(RFMenuTypes.WOODEN_COAL_FACTORY_MENU.get(), WoodenCoalFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_COAL_FACTORY_MENU.get(), CopperCoalFactoryScreen::new);
            event.register(RFMenuTypes.IRON_COAL_FACTORY_MENU.get(), IronCoalFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_COAL_FACTORY_MENU.get(), GoldenCoalFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_COAL_FACTORY_MENU.get(), EmeraldCoalFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_COAL_FACTORY_MENU.get(), DiamondCoalFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_COAL_FACTORY_MENU.get(), NetheriteCoalFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_COPPER_FACTORY_MENU.get(), WoodenCopperFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_COPPER_FACTORY_MENU.get(), CopperCopperFactoryScreen::new);
            event.register(RFMenuTypes.IRON_COPPER_FACTORY_MENU.get(), IronCopperFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_COPPER_FACTORY_MENU.get(), GoldenCopperFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_COPPER_FACTORY_MENU.get(), EmeraldCopperFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_COPPER_FACTORY_MENU.get(), DiamondCopperFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_COPPER_FACTORY_MENU.get(), NetheriteCopperFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_IRON_FACTORY_MENU.get(), WoodenIronFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_IRON_FACTORY_MENU.get(), CopperIronFactoryScreen::new);
            event.register(RFMenuTypes.IRON_IRON_FACTORY_MENU.get(), IronIronFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_IRON_FACTORY_MENU.get(), GoldenIronFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_IRON_FACTORY_MENU.get(), EmeraldIronFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_IRON_FACTORY_MENU.get(), DiamondIronFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_IRON_FACTORY_MENU.get(), NetheriteIronFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_GOLD_FACTORY_MENU.get(), WoodenGoldFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_GOLD_FACTORY_MENU.get(), CopperGoldFactoryScreen::new);
            event.register(RFMenuTypes.IRON_GOLD_FACTORY_MENU.get(), IronGoldFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_GOLD_FACTORY_MENU.get(), GoldenGoldFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_GOLD_FACTORY_MENU.get(), EmeraldGoldFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_GOLD_FACTORY_MENU.get(), DiamondGoldFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_GOLD_FACTORY_MENU.get(), NetheriteGoldFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_EMERALD_FACTORY_MENU.get(), WoodenEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_EMERALD_FACTORY_MENU.get(), CopperEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.IRON_EMERALD_FACTORY_MENU.get(), IronEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_EMERALD_FACTORY_MENU.get(), GoldenEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_EMERALD_FACTORY_MENU.get(), EmeraldEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_EMERALD_FACTORY_MENU.get(), DiamondEmeraldFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_EMERALD_FACTORY_MENU.get(), NetheriteEmeraldFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_DIAMOND_FACTORY_MENU.get(), WoodenDiamondFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_DIAMOND_FACTORY_MENU.get(), CopperDiamondFactoryScreen::new);
            event.register(RFMenuTypes.IRON_DIAMOND_FACTORY_MENU.get(), IronDiamondFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_DIAMOND_FACTORY_MENU.get(), GoldenDiamondFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_DIAMOND_FACTORY_MENU.get(), EmeraldDiamondFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_DIAMOND_FACTORY_MENU.get(), DiamondDiamondFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_DIAMOND_FACTORY_MENU.get(), NetheriteDiamondFactoryScreen::new);

            event.register(RFMenuTypes.WOODEN_DEBRIS_FACTORY_MENU.get(), WoodenDebrisFactoryScreen::new);
            event.register(RFMenuTypes.COPPER_DEBRIS_FACTORY_MENU.get(), CopperDebrisFactoryScreen::new);
            event.register(RFMenuTypes.IRON_DEBRIS_FACTORY_MENU.get(), IronDebrisFactoryScreen::new);
            event.register(RFMenuTypes.GOLDEN_DEBRIS_FACTORY_MENU.get(), GoldenDebrisFactoryScreen::new);
            event.register(RFMenuTypes.EMERALD_DEBRIS_FACTORY_MENU.get(), EmeraldDebrisFactoryScreen::new);
            event.register(RFMenuTypes.DIAMOND_DEBRIS_FACTORY_MENU.get(), DiamondDebrisFactoryScreen::new);
            event.register(RFMenuTypes.NETHERITE_DEBRIS_FACTORY_MENU.get(), NetheriteDebrisFactoryScreen::new);
        }
    }
}
