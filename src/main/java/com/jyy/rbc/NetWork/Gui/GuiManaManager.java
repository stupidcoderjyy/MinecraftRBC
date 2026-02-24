package com.jyy.rbc.NetWork.Gui;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.Container.ContainerManaManager;
import com.jyy.rbc.Util.Reference;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.CardBasicSkill;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiManaManager extends GuiContainer
{
    private static final ResourceLocation TEXTURE = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/mana_manager.png");
    private ContainerManaManager container;
    public EntityPlayer player;
    public GuiManaManager(EntityPlayer player, World world, int x, int y, int z)
    {
        super(new ContainerManaManager(player,world,x,y,z));
        this.player = player;
        this.xSize = 176;
        this.ySize = 215;
        this.container = (ContainerManaManager) inventorySlots;
    }

    @Override
    public void drawScreen(int mouseX,int mouseY,float partialTicks)
    {
        GlStateManager.color(1.0F,1.0F,1.0F,1.0F);

        super.drawDefaultBackground();
        super.drawScreen(mouseX,mouseY,partialTicks);
        super.renderHoveredToolTip(mouseX,mouseY);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks,int mouseX,int mouseY)
    {
        GlStateManager.color(1.0F,1.0F,1.0F,1.0F);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        this.mc.getTextureManager().bindTexture(TEXTURE);
        this.drawTexturedModalRect(left, top, 0, 0, this.xSize, this.ySize);
        CardBasicSkill card = CardBasicSkill.getFromID(container.cardID);
        int currentLevel = container.currentLevel;
        RBCData data = ((CardBasicSkill)ModItems.BS_MANA).getData((EntityPlayerSP) player);

        if (data.getMessageMeta() == 3)
        {
            fontRenderer.drawString(I18n.format("rbc.mm.info.time_left") + StringUtils.ticksToElapsedTime(data.getTickLeft()), left + 8, top + 121, 0x0ff0000, false);
        }

        if (!(card == null))
        {
            fontRenderer.drawString(I18n.format("rbc.mm.info.card_class") + card.getName(), left + 16, top + 42, 0xb4b4b4, false);
            if (currentLevel != 0)
            {
                fontRenderer.drawString(I18n.format("rbc.mm.info.level") + currentLevel, left + 16, top + 52, 0xb4b4b4, false);
                if (card.getMaxLevel() == currentLevel)
                {
                    fontRenderer.drawString(I18n.format("rbc.mm.info.max_level_warn"), left + 16, top + 62, 0xff0000, false);
                }
                else
                {
                    fontRenderer.drawString(I18n.format("rbc.mm.info.mana_cost") + card.getUpgradeCost(currentLevel + 1), left + 16, top + 62, 0xb4b4b4, false);
                }
            }
            else
            {
                fontRenderer.drawString(I18n.format("rbc.mm.info.not_updated_warn"),left + 16, top + 62,0xff0000,false);
            }
        }
    }
}
