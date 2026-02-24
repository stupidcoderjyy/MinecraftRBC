package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;

public class CardManaShard extends CardBase implements ICardExecutable
{
    public CardManaShard(int id)
    {
        super("mana_shard",2, 0.4F, 0, 0, false, EnumCardRarity.COMMON, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        data.setMana(data.getMana() + 1);
    }
}
