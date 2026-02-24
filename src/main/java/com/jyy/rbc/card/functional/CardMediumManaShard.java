package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;

public class CardMediumManaShard extends CardBase implements ICardExecutable
{
    public CardMediumManaShard(int id)
    {
        super("medium_mana_shard",4,0.5F,0, 0, false, EnumCardRarity.RARE, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        data.setMana(data.getMana() + 5);
    }

}
