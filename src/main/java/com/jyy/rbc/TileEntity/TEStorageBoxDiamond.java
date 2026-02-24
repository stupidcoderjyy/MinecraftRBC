package com.jyy.rbc.TileEntity;

import com.jyy.rbc.Util.Reference;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class TEStorageBoxDiamond extends TileEntity
{
    public static final String ID = Reference.MOD_ID + ":diamond_storage_box";

    private final ItemStackHandler contents = new ItemStackHandler(54)
    {
        @Override
        protected void onContentsChanged(int slot)
        {
            TEStorageBoxDiamond.this.markDirty();
            //Make sure that the changes of the slot can be saved when the game is closed
        }
    };

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound)
    {
        compound.setTag("contents", this.contents.serializeNBT());
        return super.writeToNBT(compound);
    }


    @Override
    public void readFromNBT(NBTTagCompound compound)
    {
        super.readFromNBT(compound);
        this.contents.deserializeNBT(compound.getCompoundTag("contents"));
    }

    //======================================================//
    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing)
    {
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        return itemHandlerCapability.equals(capability) || super.hasCapability(capability, facing);
    }

    @Override
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing)
    {
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        if (itemHandlerCapability.equals(capability))
        {
            if (EnumFacing.UP.equals(facing))
            {
                return itemHandlerCapability.cast(this.contents);
            }
        }
        return super.getCapability(capability, facing);
    }
}
