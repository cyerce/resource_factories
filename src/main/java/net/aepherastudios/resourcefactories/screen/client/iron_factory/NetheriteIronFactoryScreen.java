package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.client.iron_factory.IronFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.NetheriteIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class NetheriteIronFactoryScreen extends IronFactoryScreen<NetheriteIronFactoryMenu> {
    public NetheriteIronFactoryScreen(NetheriteIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
