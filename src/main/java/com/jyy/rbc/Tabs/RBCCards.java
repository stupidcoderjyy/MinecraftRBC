package com.jyy.rbc.Tabs;

import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RBCCards extends CreativeTabs
{
    public RBCCards()
    {
        super("rbc_cards");
    }

    @Override
    public ItemStack getTabIconItem()
    {
        return new ItemStack(ModItems.CARD_EXTEND_ROUND_TIME_0);
    }

}
