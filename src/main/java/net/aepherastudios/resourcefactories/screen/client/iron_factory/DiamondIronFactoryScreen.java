package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.client.iron_factory.IronFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.DiamondIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiamondIronFactoryScreen extends IronFactoryScreen<DiamondIronFactoryMenu> {
    public DiamondIronFactoryScreen(DiamondIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
