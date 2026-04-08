package net.aepherastudios.resourcefactories.screen.client.coal_factory;

import net.aepherastudios.resourcefactories.screen.menu.coal_factory.EmeraldCoalFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldCoalFactoryScreen extends CoalFactoryScreen<EmeraldCoalFactoryMenu> {
    public EmeraldCoalFactoryScreen(EmeraldCoalFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
