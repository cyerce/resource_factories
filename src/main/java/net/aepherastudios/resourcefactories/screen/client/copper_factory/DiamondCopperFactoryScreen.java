package net.aepherastudios.resourcefactories.screen.client.copper_factory;

import net.aepherastudios.resourcefactories.screen.menu.copper_factory.DiamondCopperFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiamondCopperFactoryScreen extends CopperFactoryScreen<DiamondCopperFactoryMenu> {
    public DiamondCopperFactoryScreen(DiamondCopperFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
