package net.aepherastudios.resourcefactories.screen.client.copper_factory;

import net.aepherastudios.resourcefactories.screen.menu.copper_factory.CopperCopperFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CopperCopperFactoryScreen extends CopperFactoryScreen<CopperCopperFactoryMenu> {
    public CopperCopperFactoryScreen(CopperCopperFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
