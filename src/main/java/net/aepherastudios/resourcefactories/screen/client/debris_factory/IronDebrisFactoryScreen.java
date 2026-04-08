package net.aepherastudios.resourcefactories.screen.client.debris_factory;

import net.aepherastudios.resourcefactories.screen.menu.debris_factory.IronDebrisFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronDebrisFactoryScreen extends DebrisFactoryScreen<IronDebrisFactoryMenu> {
    public IronDebrisFactoryScreen(IronDebrisFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
