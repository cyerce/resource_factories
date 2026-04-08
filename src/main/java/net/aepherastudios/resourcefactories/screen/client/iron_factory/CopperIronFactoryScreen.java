package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.client.iron_factory.IronFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.CopperIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CopperIronFactoryScreen extends IronFactoryScreen<CopperIronFactoryMenu> {
    public CopperIronFactoryScreen(CopperIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
