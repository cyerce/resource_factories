package net.aepherastudios.resourcefactories.screen.client.iron_factory;

import net.aepherastudios.resourcefactories.screen.menu.iron_factory.EmeraldIronFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldIronFactoryScreen extends IronFactoryScreen<EmeraldIronFactoryMenu> {
    public EmeraldIronFactoryScreen(EmeraldIronFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
