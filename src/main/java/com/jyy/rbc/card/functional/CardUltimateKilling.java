package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import java.io.IOException;

public class CardUltimateKilling extends CardBase implements ICardExecutable
{
    public CardUltimateKilling(int id)
    {
        super("ultimate_killing",6,0.6F,0, 90, false, EnumCardRarity.RARE, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        data.setMessageMeta(1);
        if (RBCMain.isMutiPlayerMode)
        {
            sendPacketToServer(new RBCOtherInstantEffectS(getId()), world);
        }
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        playerMP.onKillCommand();
    }
}
