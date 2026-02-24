package com.jyy.rbc.Tabs;

import com.jyy.rbc.Init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class RBCBasicSkillCards extends CreativeTabs
{
    public RBCBasicSkillCards()
    {
        super("rbc_basic_skill_cards");
    }

    @Override
    public ItemStack getTabIconItem()
    {
        return new ItemStack(ModItems.CARD_EXTEND_ROUND_TIME_0);
    }

}
