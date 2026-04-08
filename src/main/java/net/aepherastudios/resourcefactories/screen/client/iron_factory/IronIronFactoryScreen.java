package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.client.iron_factory.IronFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.IronIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronIronFactoryScreen extends IronFactoryScreen<IronIronFactoryMenu> {
    public IronIronFactoryScreen(IronIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
