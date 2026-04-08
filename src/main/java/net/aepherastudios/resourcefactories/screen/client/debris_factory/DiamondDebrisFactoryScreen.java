package net.aepherastudios.resourcefactories.screen.client.debris_factory;

import net.aepherastudios.resourcefactories.screen.menu.debris_factory.DiamondDebrisFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiamondDebrisFactoryScreen extends DebrisFactoryScreen<DiamondDebrisFactoryMenu> {
    public DiamondDebrisFactoryScreen(DiamondDebrisFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
