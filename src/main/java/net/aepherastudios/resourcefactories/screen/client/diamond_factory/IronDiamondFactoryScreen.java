package net.aepherastudios.resourcefactories.screen.client.diamond_factory;

import net.aepherastudios.resourcefactories.screen.client.emerald_factory.EmeraldFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.diamond_factory.IronDiamondFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class IronDiamondFactoryScreen extends EmeraldFactoryScreen<IronDiamondFactoryMenu> {
    public IronDiamondFactoryScreen(IronDiamondFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
