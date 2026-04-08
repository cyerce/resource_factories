package net.aepherastudios.resourcefactories.screen.client.coal_factory;

import net.aepherastudios.resourcefactories.screen.menu.coal_factory.WoodenCoalFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class WoodenCoalFactoryScreen extends CoalFactoryScreen<WoodenCoalFactoryMenu> {
    public WoodenCoalFactoryScreen(WoodenCoalFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
