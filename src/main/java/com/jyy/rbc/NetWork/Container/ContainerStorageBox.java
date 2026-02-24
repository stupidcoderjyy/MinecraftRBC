package com.jyy.rbc.NetWork.Container;

import com.jyy.rbc.Block.EnumStorageBoxType;
import com.jyy.rbc.Init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nonnull;


public class ContainerStorageBox extends Container
{
    public final World WORLD;
    public final BlockPos POS;
    public final EnumStorageBoxType type;
    public ContainerStorageBox(EntityPlayer player, World world, int x, int y, int z, EnumStorageBoxType type)
    {
        this.WORLD = world;
        this.POS = new BlockPos(x,y,z);
        TileEntity tileEntity = world.getTileEntity(this.POS);
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        IItemHandler contents = tileEntity.getCapability(itemHandlerCapability, EnumFacing.UP);
        addSlotToStorageBox(type,contents,itemHandlerCapability,tileEntity);
        InventoryPlayer inventoryPlayer = player.inventory;
        this.type = type;
        for (int i = 0; i < 3; ++i)
        {
            for (int j = 0; j < 9; ++j)
            {
                this.addSlotToContainer(new Slot(inventoryPlayer, j + i * 9 + 9, 40 + j * 18, 144 + i * 18));
            }
        }

        for (int k = 0; k < 9; ++k)
        {
            this.addSlotToContainer(new Slot(inventoryPlayer, k, 40 + k * 18, 202));
        }

    }

    @Override
    public boolean canInteractWith(EntityPlayer playerIn)
    {
        return playerIn.world.equals(this.WORLD) && playerIn.getDistanceSq(this.POS) <= 64.0;
        //Check the world in which the player and the machine are in
        //Player can only interact with the machine block when the distance between them is less than 8m
    }

    @Override
    public void detectAndSendChanges()
    {
        super.detectAndSendChanges();
    }


    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index)
    {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack())
        {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();
            int InvStart = getInvStartIndex(type);
            int InvEnd = getInvEndIndex(type);
            int CntStart = getContainerStartIndex(type);
            int CntEnd = getContainerEndIndex(type);
            if (index <= InvEnd && index >= InvStart)
            {
                if (!this.mergeItemStack(itemstack1, CntStart, CntEnd + 1, false))
                {
                    return ItemStack.EMPTY;
                }
            }
            else if (!this.mergeItemStack(itemstack1, InvStart, InvEnd+1, false))
            {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty())
            {
                slot.putStack(ItemStack.EMPTY);
            }
            else
            {
                slot.onSlotChanged();
            }
        }

        return itemstack;

    }




    private void addSlotToStorageBox(EnumStorageBoxType type, IItemHandler slot,Capability<IItemHandler> capability,TileEntity te)
    {
        switch (type)
        {
            case WOOD:
                for (int lines = 0 ; lines <= 3 ; lines ++)
                {
                    for (int rows = 0 ; rows <= 3 ;rows ++)
                    {
                        this.addSlotToContainer(new SlotItemHandler(slot,rows + lines *4,83 + rows * 18,47 + lines * 18));
                    }
                }
                break;
            case IRON:
                for (int lines = 0 ; lines <= 3 ; lines ++)
                {
                    for (int rows = 0 ; rows <= 5 ;rows ++)
                    {
                        this.addSlotToContainer(new SlotItemHandler(slot,rows + lines * 6,66 + rows * 18,48 + lines * 18));
                    }
                }
                break;
            case GOLD:
                for (int lines = 0 ; lines <= 5 ; lines ++)
                {
                    for (int rows = 0 ; rows <= 5 ;rows ++)
                    {
                        this.addSlotToContainer(new SlotItemHandler(slot,rows + lines * 6,69 + rows * 18,10 + lines * 18));
                    }
                }
                break;
            case DIAMOND:
                for (int lines = 0 ; lines <= 5 ; lines ++)
                {
                    for (int rows = 0 ; rows <= 8 ;rows ++)
                    {
                        this.addSlotToContainer(new SlotItemHandler(slot,rows + lines * 9,40 + rows * 18,12 + lines * 18));
                    }
                }
                break;
            case ULTIMATE:
                IItemHandler id = te.getCapability(capability, EnumFacing.NORTH);
                this.addSlotToContainer(new ContainerStorageBox.slotIDCard(id,0,218,139));
                this.addSlotToContainer(new ContainerStorageBox.slotIDCard2(id,1,218,186));
                for (int lines = 0 ; lines <= 5 ; lines ++)
                {
                    for (int rows = 0 ; rows <= 11 ;rows ++)
                    {
                        this.addSlotToContainer(new SlotItemHandler(slot,rows + lines * 12,12 + rows * 18,12 + lines * 18));
                    }
                }
                break;
        }
    }


    public static int getInvStartIndex(EnumStorageBoxType type)
    {
        switch (type)
        {
            case WOOD:
                return 16;
            case IRON:
                return 24;
            case GOLD:
                return 36;
            case DIAMOND:
                return 54;
            case ULTIMATE:
                return 74;
        }
        return 0;
    }

    public static int getInvEndIndex(EnumStorageBoxType type)
    {
        return getInvStartIndex(type) + 35;
    }

    public static int getContainerStartIndex(EnumStorageBoxType type)
    {
        return type == EnumStorageBoxType.ULTIMATE ? 2 : 0;
    }

    public static int getContainerEndIndex(EnumStorageBoxType type)
    {
        return getInvStartIndex(type) -1 ;
    }

    @Override
    public boolean canDragIntoSlot(Slot slotIn)
    {
        if (type == EnumStorageBoxType.ULTIMATE)
        {
            return slotIn.getSlotIndex() != 1;
        }
        return true;
    }

    public static class slotIDCard extends SlotItemHandler
    {

        public slotIDCard(IItemHandler itemHandler, int index, int xPosition, int yPosition)
        {
            super(itemHandler, index, xPosition, yPosition);
        }

        @Override
        public boolean isItemValid(@Nonnull ItemStack stack)
        {
            return stack.getItem().equals(ModItems.ID_CARD);
        }
    }

    public static class slotIDCard2 extends SlotItemHandler
    {

        public slotIDCard2(IItemHandler itemHandler, int index, int xPosition, int yPosition)
        {
            super(itemHandler, index, xPosition, yPosition);
        }

        @Override
        public boolean isItemValid(@Nonnull ItemStack stack)
        {
            return false;
        }
    }

}
