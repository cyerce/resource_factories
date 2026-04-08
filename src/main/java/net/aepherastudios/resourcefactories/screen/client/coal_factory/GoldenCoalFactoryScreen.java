package net.aepherastudios.resourcefactories.screen.client.coal_factory;

import net.aepherastudios.resourcefactories.screen.menu.coal_factory.GoldenCoalFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class GoldenCoalFactoryScreen extends CoalFactoryScreen<GoldenCoalFactoryMenu> {
    public GoldenCoalFactoryScreen(GoldenCoalFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
