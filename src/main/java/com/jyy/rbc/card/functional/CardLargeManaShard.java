package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;

public class CardLargeManaShard extends CardBase implements ICardExecutable
{
    public CardLargeManaShard(int id)
    {
        super("large_mana_shard", 6, 1.0F, 0, 0, false, EnumCardRarity.LEGENDARY, 1, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data) {
        data.setMana(data.getMana() + 20);
        data.setMaxMana(data.getMaxMana() + 25);
    }
}
