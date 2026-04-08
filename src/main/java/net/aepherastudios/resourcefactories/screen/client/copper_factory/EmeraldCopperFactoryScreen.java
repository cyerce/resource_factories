package net.aepherastudios.resourcefactories.screen.client.copper_factory;

import net.aepherastudios.resourcefactories.screen.menu.copper_factory.EmeraldCopperFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldCopperFactoryScreen extends CopperFactoryScreen<EmeraldCopperFactoryMenu> {
    public EmeraldCopperFactoryScreen(EmeraldCopperFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
