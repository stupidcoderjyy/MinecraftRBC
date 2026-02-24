package com.jyy.rbc.NetWork.Gui.GuiHelper;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class ModGuiButton extends GuiButton
{
    public static ResourceLocation TEXTURE_LOCATION;
    private final int ICON_X;
    private final int ICON_Y;
    private final int TEXTURE_X;
    private final int TEXTURE_Y;

    public ModGuiButton(int buttonID, int x, int y, ResourceLocation iconTextureIn, int iconXIn, int iconYIn, int iconWidth, int iconHeight, String iconText, int textureX, int textureY)
    {
        super(buttonID, x, y, iconWidth, iconHeight, iconText);
        this.ICON_X = iconXIn;
        this.ICON_Y = iconYIn;
        TEXTURE_LOCATION = iconTextureIn;
        this.TEXTURE_X = textureX;
        this.TEXTURE_Y = textureY;
    }

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY, float partialTicks)
    {
        mc.getTextureManager().bindTexture(TEXTURE_LOCATION);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.drawTexturedModalRect(this.x, this.y, this.TEXTURE_X, this.TEXTURE_Y, this.width, this.height);
    }
}
