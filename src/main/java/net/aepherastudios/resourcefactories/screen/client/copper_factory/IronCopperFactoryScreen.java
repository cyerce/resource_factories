package net.aepherastudios.resourcefactories.screen.client.copper_factory;

import net.aepherastudios.resourcefactories.screen.menu.copper_factory.IronCopperFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronCopperFactoryScreen extends CopperFactoryScreen<IronCopperFactoryMenu> {
    public IronCopperFactoryScreen(IronCopperFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
