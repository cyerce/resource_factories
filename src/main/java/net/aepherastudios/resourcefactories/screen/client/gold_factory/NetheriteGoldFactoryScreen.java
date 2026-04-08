package net.aepherastudios.resourcefactories.screen.client.gold_factory;

import net.aepherastudios.resourcefactories.screen.menu.gold_factory.NetheriteGoldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class NetheriteGoldFactoryScreen extends GoldFactoryScreen<NetheriteGoldFactoryMenu> {
    public NetheriteGoldFactoryScreen(NetheriteGoldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
