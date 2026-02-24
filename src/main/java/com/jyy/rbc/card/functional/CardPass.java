package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class CardPass extends CardBase implements ICardExecutable
{
    public CardPass(int id)
    {
        super("pardon",4, 0.5F,0,25,false, EnumCardRarity.RARE,0,id);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void executeC(World world, EntityPlayerSP playerSP,RBCData data)
    {
        if (data.getMessageMeta()==3)
        {
            data.setMessageMeta(1);
        }
    }
}
