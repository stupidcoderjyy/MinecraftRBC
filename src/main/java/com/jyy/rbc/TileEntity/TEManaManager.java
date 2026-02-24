package com.jyy.rbc.TileEntity;

import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.Gui.GuiManaManager;
import com.jyy.rbc.Util.Reference;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.CardBasicSkill;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.apache.logging.log4j.LogManager;

import javax.annotation.Nullable;
import java.util.Objects;

public class TEManaManager extends TileEntity implements ITickable
{
    public static final String ID = Reference.MOD_ID + ":mana_manager";
    public boolean outputReady = false;
    public int cardID = -1;
    public int currentLevel = 0;

    private final ItemStackHandler up = new ItemStackHandler(3)
    {
        @Override
        protected void onContentsChanged(int slot)
        {
            TEManaManager.this.markDirty();
        }
    };

    @Override
    public void readFromNBT(NBTTagCompound compound)
    {
        this.up.deserializeNBT(compound.getCompoundTag("up"));
        super.readFromNBT(compound);
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound)
    {
        compound.setTag("up",this.up.serializeNBT());
        return super.writeToNBT(compound);
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing)
    {
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        return itemHandlerCapability.equals(capability) || super.hasCapability(capability,facing);
    }

    @Nullable
    @Override
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing)
    {
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        if (itemHandlerCapability.equals(capability))
        {
            if (EnumFacing.UP.equals(facing))
            {
                return itemHandlerCapability.cast(this.up);
            }
        }
        return super.getCapability(capability, facing);
    }

    @Override
    public void update()
    {
        ItemStack input1 = up.getStackInSlot(0), input2 = up.getStackInSlot(1), out = up.getStackInSlot(2);
        //if the output slot is empty,there could be 2 circumstances.the first is that the input slots aren't valid
        boolean isSlot1Valid = isInput1Valid(input1);
        boolean isSlot2Valid = isInput2Valid(input2,input1);
        if (out.getCount() == 0 && !world.isRemote)
        {
            if (isSlot1Valid && isSlot2Valid)
            {
                int level = CardBasicSkill.getLevel(input1);
                CardBasicSkill card = (CardBasicSkill) input1.getItem();
                if (outputReady)
                {
                    //player takes away the output card
                    up.setStackInSlot(0, ItemStack.EMPTY);
                    input2.setCount(input2.getCount() - card.getUpgradeCost( level+ 1));
                    outputReady = false;
                }
                else
                {
                    //generate the output card
                    ItemStack stack = input1.copy();
                    stack.getTagCompound().setTag("not_activated",new NBTTagCompound());
                    stack.getTagCompound().setInteger("level", level + 1);
                    up.setStackInSlot(2, stack);
                    outputReady = true;
                }
            }
        }
        else
        {
            //in case the player takes away some of the ingredients after generating the output card
            if (!isSlot1Valid || !isSlot2Valid)
            {
                up.setStackInSlot(2,ItemStack.EMPTY);
                outputReady = false;
            }
        }

        if (input1.getItem() instanceof CardBasicSkill)
        {
            cardID = ((CardBasicSkill)input1.getItem()).getId();
            currentLevel = CardBasicSkill.getLevel(input1);
            if (input1.hasTagCompound() && input1.getTagCompound().hasKey("not_activated"))
            {
                currentLevel = 0;
            }
        }
        else
        {
            cardID = -1;
            currentLevel = 0;
        }


    }

    private static boolean isInput1Valid(ItemStack stack)
    {
        if (stack.getItem() instanceof CardBasicSkill)
        {
            if (stack.hasTagCompound())
            {
                if (!stack.getTagCompound().hasKey("not_activated"))
                {
                    assert stack.getTagCompound() != null;
                    int level = stack.getTagCompound().getInteger("level");
                    int maxLevel = ((CardBasicSkill) stack.getItem()).getMaxLevel();
                    return maxLevel > level;
                }
            }
        }
        return false;
    }

    private static boolean isInput2Valid(ItemStack stack,ItemStack cardStack)
    {
        if (stack.getItem().equals(ModItems.M_MANA_SHARD) && cardStack.getItem() instanceof CardBasicSkill)
        {
            return stack.getCount() >= ((CardBasicSkill) cardStack.getItem()).getUpgradeCost(CardBasicSkill.getLevel(cardStack) + 1);
        }
        return false;
    }
}
