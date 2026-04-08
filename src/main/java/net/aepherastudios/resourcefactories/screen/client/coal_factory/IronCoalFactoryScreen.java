package net.aepherastudios.resourcefactories.screen.client.coal_factory;

import net.aepherastudios.resourcefactories.screen.menu.coal_factory.IronCoalFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronCoalFactoryScreen extends CoalFactoryScreen<IronCoalFactoryMenu> {
    public IronCoalFactoryScreen(IronCoalFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
