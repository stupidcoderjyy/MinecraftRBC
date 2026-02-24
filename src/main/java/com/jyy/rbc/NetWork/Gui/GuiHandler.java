package com.jyy.rbc.NetWork.Gui;

import com.jyy.rbc.Block.EnumStorageBoxType;
import com.jyy.rbc.NetWork.Container.ContainerManaManager;
import com.jyy.rbc.NetWork.Container.ContainerStorageBox;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {
    public static final int WOODEN_STORAGE_BOX = 1;
    public static final int IRON_STORAGE_BOX = 2;
    public static final int DIAMOND_STORAGE_BOX = 4;
    public static final int GOLDEN_STORAGE_BOX = 5;
    public static final int ULTIMATE_STORAGE_BOX = 6;
    public static final int MANA_MANAGER = 7;
    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z)
    {
        player.getInventoryEnderChest();
        switch (id)
        {
            case 1:
                return new ContainerStorageBox(player,world,x,y,z, EnumStorageBoxType.WOOD);
            case 2:
                return new ContainerStorageBox(player,world,x,y,z,EnumStorageBoxType.IRON);
            case 4:
                return new ContainerStorageBox(player,world,x,y,z,EnumStorageBoxType.DIAMOND);
            case 5:
                return new ContainerStorageBox(player,world,x,y,z,EnumStorageBoxType.GOLD);
            case 6:
                return new ContainerStorageBox(player,world,x,y,z,EnumStorageBoxType.ULTIMATE);
            case 7:
                return new ContainerManaManager(player,world,x,y,z);
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z)
    {
        TileEntity te = world.getTileEntity(new BlockPos(x,y,z));
        switch (id)
        {
            case 1:
                return new GuiStorageBox(player,world,x,y,z, EnumStorageBoxType.WOOD);
            case 2:
                return new GuiStorageBox(player,world,x,y,z,EnumStorageBoxType.IRON);
            case 4:
                return new GuiStorageBox(player,world,x,y,z,EnumStorageBoxType.DIAMOND);
            case 5:
                return new GuiStorageBox(player,world,x,y,z,EnumStorageBoxType.GOLD);
            case 6:
                return new GuiStorageBox(player,world,x,y,z,EnumStorageBoxType.ULTIMATE);
            case 7:
                return new GuiManaManager(player,world,x,y,z);
        }
        return null;
    }
}
