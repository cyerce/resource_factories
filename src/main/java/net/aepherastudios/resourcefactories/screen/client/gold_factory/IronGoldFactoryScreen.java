package net.aepherastudios.resourcefactories.screen.client.gold_factory;

import net.aepherastudios.resourcefactories.screen.menu.gold_factory.IronGoldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronGoldFactoryScreen extends GoldFactoryScreen<IronGoldFactoryMenu> {
    public IronGoldFactoryScreen(IronGoldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
