package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import com.jyy.rbc.structure.structures.StructureAnvilTrap;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public class CardAnvilTrap extends CardBase implements ICardExecutable
{

    public CardAnvilTrap(int id)
    {
        super("pizza", 8, 0.8F, 0, 35, false, EnumCardRarity.EPIC, 0,id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP)
    {
        new StructureAnvilTrap().generate(world,playerMP.getPosition(), world.rand);
    }
}
