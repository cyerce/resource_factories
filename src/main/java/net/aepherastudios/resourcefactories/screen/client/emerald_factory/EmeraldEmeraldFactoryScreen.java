package net.aepherastudios.resourcefactories.screen.client.emerald_factory;

import net.aepherastudios.resourcefactories.screen.client.diamond_factory.DiamondFactoryScreen;
import net.aepherastudios.resourcefactories.screen.menu.emerald_factory.EmeraldEmeraldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldEmeraldFactoryScreen extends DiamondFactoryScreen<EmeraldEmeraldFactoryMenu> {
    public EmeraldEmeraldFactoryScreen(EmeraldEmeraldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
