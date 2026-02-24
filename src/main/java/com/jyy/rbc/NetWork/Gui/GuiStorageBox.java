package com.jyy.rbc.NetWork.Gui;

import com.jyy.rbc.Block.EnumStorageBoxType;
import com.jyy.rbc.NetWork.Container.ContainerStorageBox;
import com.jyy.rbc.NetWork.Gui.GuiHelper.ModGuiButton;
import com.jyy.rbc.TileEntity.TEStorageBoxUltimate;
import com.jyy.rbc.Util.Reference;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;

import javax.annotation.Nonnull;
import java.io.IOException;

@SideOnly(Side.CLIENT)
public class GuiStorageBox extends GuiContainer
{
    private static final ResourceLocation TEXTURE_WOOD = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/wooden_storage_box.png");
    private static final ResourceLocation TEXTURE_IRON = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/iron_storage_box.png");
    private static final ResourceLocation TEXTURE_DIAMOND = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/diamond_storage_box.png");
    private static final ResourceLocation TEXTURE_GOLD = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/golden_storage_box.png");
    private static final ResourceLocation TEXTURE_ULTIMATE = new ResourceLocation(Reference.MOD_ID + ":textures/gui/container/ultimate_storage_box.png");
    private GuiTextField nameField;
    public static String name = "";

    private final EnumStorageBoxType type;
    public GuiStorageBox(EntityPlayer player, World world, int x, int y, int z, EnumStorageBoxType type)
    {
        super(new ContainerStorageBox(player,world,x,y,z,type));
        this.type = type;
        this.xSize = 256;
        this.ySize = 225;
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
        this.mc.getTextureManager().bindTexture(getTexture(type));
        this.drawTexturedModalRect(left, top, 0, 0, this.xSize, this.ySize);
        if (type == EnumStorageBoxType.ULTIMATE)
        {
            this.nameField.drawTextBox();
        }
    }

    @Override
    public void initGui()
    {
        super.initGui();
        int i = (this.width - this.xSize) / 2;
        int j = (this.height - this.ySize) / 2;
        Keyboard.enableRepeatEvents(true);
        this.nameField = new GuiTextField(0, this.fontRenderer, i+236, j+8, 103, 12);
        this.nameField.setTextColor(16777215);
        this.nameField.setDisabledTextColour(16777215);
        this.nameField.setEnableBackgroundDrawing(true);
        this.nameField.setMaxStringLength(35);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException
    {
        this.nameField.textboxKeyTyped(typedChar, keyCode);
        if (!this.mc.gameSettings.keyBindInventory.isActiveAndMatches(keyCode))
        {
            super.keyTyped(typedChar, keyCode);
        }
        name = this.nameField.getText();
    }

    @Nonnull
    private ResourceLocation getTexture(EnumStorageBoxType type)
    {
        switch (type)
        {
            case WOOD:
                return TEXTURE_WOOD;
            case IRON:
                return TEXTURE_IRON;
            case GOLD:
                return TEXTURE_GOLD;
            case DIAMOND:
                return TEXTURE_DIAMOND;
            case ULTIMATE:
                return TEXTURE_ULTIMATE;
        }
        return TEXTURE_ULTIMATE;
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.nameField.mouseClicked(mouseX, mouseY, mouseButton);
    }

}
