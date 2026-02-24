package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import java.io.IOException;

public class CardAppleOfSummoner3 extends CardBase implements ICardExecutable
{
    public CardAppleOfSummoner3(int id)
    {
        super("summoner_3", 4, 0.5F, 0, 80, false, EnumCardRarity.EPIC, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        if(RBCMain.isMutiPlayerMode)
        {
            sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
        }
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        summon(world,playerMP,1.0D,1.0D);
    }


    private static void summon(World world, EntityPlayerMP playerMP,double deltaX,double deltaZ)
    {
        EntityWither entity1 = new EntityWither(world);
        entity1.ignite();
        entity1.setPositionAndUpdate(playerMP.posX + deltaX,playerMP.posY ,playerMP.posZ + deltaZ);
        world.spawnEntity(entity1);
        entity1.onAddedToWorld();
    }
}
