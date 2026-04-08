package net.aepherastudios.resourcefactories.screen.client.debris_factory;

import net.aepherastudios.resourcefactories.screen.menu.debris_factory.GoldenDebrisFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class GoldenDebrisFactoryScreen extends DebrisFactoryScreen<GoldenDebrisFactoryMenu> {
    public GoldenDebrisFactoryScreen(GoldenDebrisFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
