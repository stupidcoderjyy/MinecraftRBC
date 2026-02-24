package com.jyy.rbc.NetWork.Container;

import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.TileEntity.TEManaManager;
import com.jyy.rbc.card.CardBasicSkill;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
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

public class ContainerManaManager extends Container
{
    private World world;
    private BlockPos pos;
    private IItemHandler up;

    public int cardID = -1;
    public int currentLevel = 0;

    public ContainerManaManager(EntityPlayer player,World world,int x,int y,int z)
    {
        this.world = world;
        this.pos = new BlockPos(x,y,z);
        TileEntity te = world.getTileEntity(pos);
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        up = te.getCapability(itemHandlerCapability, EnumFacing.UP);

        InventoryPlayer inventoryPlayer = player.inventory;
        this.addSlotToContainer(new SlotItemHandler(up,0,16,87));
        addSlotToContainer(new SlotItemHandler(up,1,45,87));
        addSlotToContainer(new SlotOUT(up,2,121,87));

        for (int i = 0; i < 3; ++i)
        {
            for (int j = 0; j < 9; ++j)
            {
                this.addSlotToContainer(new Slot(inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 133 + i * 18));
            }
        }

        for (int k = 0; k < 9; ++k)
        {
            this.addSlotToContainer(new Slot(inventoryPlayer, k, 8 + k * 18, 191));
        }

    }


    @Override
    public boolean canInteractWith(EntityPlayer playerIn)
    {
        return playerIn.world.equals(this.world) && playerIn.getDistanceSq(this.pos) <= 64.0F;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player,int index)
    {
        Slot slot = this.inventorySlots.get(index);
        ItemStack stack = slot.getStack();
        ItemStack stack1 = stack.copy();


        if (index < 3)
        {
            if (!this.mergeItemStack(stack, 3, 39, true))
            {
                return ItemStack.EMPTY;
            }
        }
        else
        {
            if (stack.getItem() instanceof CardBasicSkill && !inventorySlots.get(0).getHasStack())
            {
                this.inventorySlots.get(0).putStack(stack);
                slot.putStack(ItemStack.EMPTY);
            }
            else if (stack.getItem().equals(ModItems.M_MANA_SHARD))
            {
                int invCount = stack.getCount();
                int slotCount = inventorySlots.get(1).getStack().getCount();
                if (slotCount == 0)
                {
                    inventorySlots.get(1).putStack(stack);
                    slot.putStack(ItemStack.EMPTY);
                }
                else if (invCount + slotCount <= 64)
                {
                    slot.putStack(ItemStack.EMPTY);
                    inventorySlots.get(1).getStack().setCount(slotCount + invCount);
                }
                else
                {
                    inventorySlots.get(1).getStack().setCount(64);
                    stack.setCount(invCount + slotCount - 64);
                }
            }
            return ItemStack.EMPTY;
        }

        if(stack.isEmpty())
        {
            slot.putStack(ItemStack.EMPTY);
        }
        else
        {
            slot.onSlotChanged();
        }
        return stack1;
    }

    @Override
    public boolean canDragIntoSlot(Slot slotIn)
    {
        switch (slotIn.getSlotIndex())
        {
            case 0:
                return slotIn.getStack().getItem() instanceof CardBasicSkill;
            case 1:
                return slotIn.getStack().getItem().equals(ModItems.M_MANA_SHARD);
            case 2:
                return false;
        }
        return false;
    }

    @Override
    public void detectAndSendChanges()
    {
        super.detectAndSendChanges();
        TileEntity te = world.getTileEntity(pos);
        if (te instanceof TEManaManager)
        {
            int cardIDS = ((TEManaManager)te).cardID;
            int currentLevelS = ((TEManaManager)te).currentLevel;

            if (cardID != cardIDS)
            {
                cardID = cardIDS;
                for (IContainerListener listener : this.listeners)
                {
                    listener.sendWindowProperty(this,0,cardIDS);
                }
            }
            if (currentLevel != currentLevelS)
            {
                currentLevel = currentLevelS;
                for (IContainerListener listener : this.listeners)
                {
                    listener.sendWindowProperty(this,1,currentLevelS);
                }
            }
        }
    }

    @Override
    public void updateProgressBar(int id, int data)
    {
        switch (id)
        {
            case 0:
                cardID = data;
                break;
            case 1:
                currentLevel = data;
                break;
        }
    }

    public static class SlotOUT extends SlotItemHandler
    {

        public SlotOUT(IItemHandler itemHandler, int index, int xPosition, int yPosition)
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
