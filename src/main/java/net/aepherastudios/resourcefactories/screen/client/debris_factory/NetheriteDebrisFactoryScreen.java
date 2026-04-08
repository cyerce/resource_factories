package net.aepherastudios.resourcefactories.screen.client.debris_factory;

import net.aepherastudios.resourcefactories.screen.menu.debris_factory.NetheriteDebrisFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class NetheriteDebrisFactoryScreen extends DebrisFactoryScreen<NetheriteDebrisFactoryMenu> {
    public NetheriteDebrisFactoryScreen(NetheriteDebrisFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
