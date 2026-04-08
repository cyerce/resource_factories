package net.aepherastudios.resourcefactories.screen.client.diamond_factory;

import net.aepherastudios.resourcefactories.screen.client.emerald_factory.EmeraldFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.diamond_factory.CopperDiamondFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CopperDiamondFactoryScreen extends EmeraldFactoryScreen<CopperDiamondFactoryMenu> {
    public CopperDiamondFactoryScreen(CopperDiamondFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
