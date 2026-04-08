package net.aepherastudios.resourcefactories.screen.client.gold_factory;

import net.aepherastudios.resourcefactories.screen.menu.gold_factory.EmeraldGoldFactoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class EmeraldGoldFactoryScreen extends GoldFactoryScreen<EmeraldGoldFactoryMenu> {
    public EmeraldGoldFactoryScreen(EmeraldGoldFactoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
