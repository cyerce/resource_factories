package net.aepherastudios.resourcefactories.screen.client.gold_factory;

import net.aepherastudios.resourcefactories.screen.menu.gold_factory.DiamondGoldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiamondGoldFactoryScreen extends GoldFactoryScreen<DiamondGoldFactoryMenu> {
    public DiamondGoldFactoryScreen(DiamondGoldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
