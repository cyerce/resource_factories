package net.aepherastudios.resourcefactories.screen.client.coal_factory;

import net.aepherastudios.resourcefactories.screen.menu.coal_factory.DiamondCoalFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DiamondCoalFactoryScreen extends CoalFactoryScreen<DiamondCoalFactoryMenu> {
    public DiamondCoalFactoryScreen(DiamondCoalFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
