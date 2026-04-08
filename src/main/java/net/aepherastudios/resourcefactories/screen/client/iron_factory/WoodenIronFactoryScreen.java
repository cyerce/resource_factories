package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.client.iron_factory.IronFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.WoodenIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class WoodenIronFactoryScreen extends IronFactoryScreen<WoodenIronFactoryMenu> {
    public WoodenIronFactoryScreen(WoodenIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
