package net.aepherastudios.resourcefactories.screen.client.copper_factory;

import net.aepherastudios.resourcefactories.screen.menu.copper_factory.NetheriteCopperFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class NetheriteCopperFactoryScreen extends CopperFactoryScreen<NetheriteCopperFactoryMenu> {
    public NetheriteCopperFactoryScreen(NetheriteCopperFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
