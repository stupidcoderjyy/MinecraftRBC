package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import java.io.IOException;

public class CardAppleOfSummoner1 extends CardBase implements ICardExecutable
{
    public CardAppleOfSummoner1(int id)
    {
        super("summoner_1", 4, 0.5F, 0, 15, false, EnumCardRarity.COMMON, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        EntityIronGolem entityIronGolem = new EntityIronGolem(world);
        entityIronGolem.setPlayerCreated(true);
        entityIronGolem.setPositionAndUpdate(playerMP.posX + 1.0D,playerMP.posY ,playerMP.posZ + 1.0D);
        world.spawnEntity(entityIronGolem);
        entityIronGolem.onAddedToWorld();
    }
}
