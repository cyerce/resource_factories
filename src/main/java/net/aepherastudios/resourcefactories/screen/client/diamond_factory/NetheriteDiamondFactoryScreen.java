package net.aepherastudios.resourcefactories.screen.client.diamond_factory;

import net.aepherastudios.resourcefactories.screen.client.emerald_factory.EmeraldFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.diamond_factory.NetheriteDiamondFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class NetheriteDiamondFactoryScreen extends EmeraldFactoryScreen<NetheriteDiamondFactoryMenu> {
    public NetheriteDiamondFactoryScreen(NetheriteDiamondFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
