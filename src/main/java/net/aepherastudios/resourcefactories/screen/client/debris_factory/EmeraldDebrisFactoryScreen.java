package net.aepherastudios.resourcefactories.screen.client.debris_factory;

import net.aepherastudios.resourcefactories.screen.menu.debris_factory.EmeraldDebrisFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldDebrisFactoryScreen extends DebrisFactoryScreen<EmeraldDebrisFactoryMenu> {
    public EmeraldDebrisFactoryScreen(EmeraldDebrisFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
