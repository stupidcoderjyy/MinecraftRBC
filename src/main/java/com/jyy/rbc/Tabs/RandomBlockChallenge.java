package com.jyy.rbc.Tabs;

import com.jyy.rbc.Init.ModBlocks;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RandomBlockChallenge extends CreativeTabs
{
    public RandomBlockChallenge()
    {
        super("random_block_challenge");
    }

    @Override
    public ItemStack getTabIconItem()
    {
        return new ItemStack(Item.getItemFromBlock(ModBlocks.ULTIMATE_STORAGE_BOX));
    }
}