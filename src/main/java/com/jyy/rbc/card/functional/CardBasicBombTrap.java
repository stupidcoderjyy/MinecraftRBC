package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import com.jyy.rbc.structure.structures.StructureTNTTrap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class CardBasicBombTrap extends CardBase implements ICardExecutable
{
    public CardBasicBombTrap(int id)
    {
        super("bomb_trap", 4, 0.5F, 0, 25, false, EnumCardRarity.RARE, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP)
    {
        new StructureTNTTrap().generate(world, playerMP.getPosition(), world.rand);
    }
}

