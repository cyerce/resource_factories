package net.aepherastudios.resourcefactories.screen.client.gold_factory;

import net.aepherastudios.resourcefactories.screen.menu.gold_factory.WoodenGoldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class WoodenGoldFactoryScreen extends GoldFactoryScreen<WoodenGoldFactoryMenu> {
    public WoodenGoldFactoryScreen(WoodenGoldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
