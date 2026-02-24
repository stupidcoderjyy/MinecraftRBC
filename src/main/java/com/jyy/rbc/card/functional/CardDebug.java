package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;

public class CardDebug extends CardBase implements ICardExecutable
{
    public CardDebug(int id)
    {
        super("debug",20, 1.0F, 0, 0, false, EnumCardRarity.CREATIVE_ONLY, 99, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        data.setMaxMana(999999999);
        data.setMana(data.getMaxMana());
    }


}
