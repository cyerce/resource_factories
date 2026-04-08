package net.aepherastudios.resourcefactories.screen.client.emerald_factory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.screen.menu.AbstractItemProductionFactoryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;


public abstract class EmeraldFactoryScreen<T extends AbstractItemProductionFactoryMenu> extends AbstractContainerScreen<T> {

    private final T menu;

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ResourceFactories.MOD_ID, "textures/gui/factory.png");

    public EmeraldFactoryScreen(T menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.menu = menu;
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderProgressMeter(guiGraphics, x, y);
    }

    private void renderProgressMeter(GuiGraphics guiGraphics, int x, int y) {
        if (menu.isCrafting()) {
            guiGraphics.blit(TEXTURE, x + 22, y + 58, 0, 166, menu.getScaledProgress(), 7);
        }
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int mouseX, int mouseY, float delta) {
        super.render(pGuiGraphics, mouseX, mouseY, delta);
        renderTooltip(pGuiGraphics, mouseX, mouseY);
    }
}
