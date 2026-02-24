package com.jyy.rbc.TileEntity;

import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.Gui.GuiStorageBox;
import com.jyy.rbc.Util.Reference;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class TEStorageBoxUltimate extends TileEntity implements ITickable
{
    public static final String ID = Reference.MOD_ID + ":ultimate_storage_box";

    private boolean isWritten = false;
    private boolean isRead = false;
    private final ItemStackHandler contents = new ItemStackHandler(72)
    {
        @Override
        protected void onContentsChanged(int slot)
        {
            TEStorageBoxUltimate.this.markDirty();
            //Make sure that the changes of the slot can be saved when the game is closed
        }
    };

    private final ItemStackHandler id = new ItemStackHandler(2)
    {
        @Override
        protected void onContentsChanged(int slot)
        {
            TEStorageBoxUltimate.this.markDirty();
            //Make sure that the changes of the slot can be saved when the game is closed
        }
    };

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound)
    {
        compound.setTag("contents", this.contents.serializeNBT());
        compound.setTag("id",this.id.serializeNBT());
        return super.writeToNBT(compound);
    }


    @Override
    public void readFromNBT(NBTTagCompound compound)
    {
        super.readFromNBT(compound);
        this.contents.deserializeNBT(compound.getCompoundTag("contents"));
        this.id.deserializeNBT(compound.getCompoundTag("id"));
    }

    //======================================================//
    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing)
    {
        if (facing != EnumFacing.UP && facing != EnumFacing.NORTH)
        {
            return false;
        }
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
            else if (EnumFacing.NORTH.equals(facing))
            {
                return itemHandlerCapability.cast(this.id);
            }
        }
        return super.getCapability(capability, facing);
    }

    @Override
    public void update()
    {
        if (!world.isRemote)
        {
            ItemStack idInput = id.getStackInSlot(0);
            ItemStack idOutput = id.getStackInSlot(1);

            if (idOutput.equals(ItemStack.EMPTY))
            {
                if (isWritten)
                {
                    clearAllSlot(contents);
                    id.setStackInSlot(0,ItemStack.EMPTY);
                    isWritten = false;
                    return;
                }
                else if (isRead)
                {
                    NBTTagCompound compound = idInput.getTagCompound();
                    contents.deserializeNBT(compound.getCompoundTag("slot"));
                    id.setStackInSlot(0,ItemStack.EMPTY);
                    isRead = false;
                    return;
                }
            }
            if (idInput.getItem().equals(ModItems.ID_CARD))
            {
                if (!idInput.hasTagCompound())
                {
                    NBTTagCompound compound = new NBTTagCompound();
                    compound.setTag("slot", contents.serializeNBT());
                    if (!GuiStorageBox.name.equals(""))
                    {
                        compound.setString("name", GuiStorageBox.name);
                    }
                    ItemStack stackOutput = new ItemStack(ModItems.ID_CARD);
                    stackOutput.setTagCompound(compound);
                    id.setStackInSlot(1, stackOutput);

                    isWritten = true;
                }
                else if (isSlotAllEmpty(contents))
                {
                    id.setStackInSlot(1,new ItemStack(ModItems.ID_CARD));
                    isRead = true;
                }
            }
            else if (idInput.equals(ItemStack.EMPTY))
            {
                if (isRead || isWritten)
                {
                    id.setStackInSlot(1,ItemStack.EMPTY);
                    isWritten = false;
                    isRead = false;
                }
            }
        }
    }

    private static boolean isSlotAllEmpty(IItemHandler contents)
    {
        for ( int i = 0 ; i <= 71 ; i ++)
        {
            if (!(contents.getStackInSlot(i).getCount() == 0))
            {
                return false;
            }
        }
        return true;
    }

    private static void clearAllSlot(IItemHandler contents)
    {
        for (int i = 0 ; i <= 71; i ++)
        {
            contents.getStackInSlot(i).setCount(0);
        }
    }
}
