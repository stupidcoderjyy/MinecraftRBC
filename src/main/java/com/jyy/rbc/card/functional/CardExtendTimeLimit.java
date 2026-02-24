package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class CardExtendTimeLimit extends CardBase implements ICardExecutable
{

    public CardExtendTimeLimit(int id)
    {
        super("extend_0",4, 0.5F, 1, 20, false, EnumCardRarity.EPIC,0,id);
    }


    @Override
    @SideOnly(Side.CLIENT)
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
       data.setTickLeft(data.getTickLeft() + 6000);
       data.setSecondLimit(data.getSecondLimit() + 300);
    }

}
