package com.jyy.rbc.NetWork.message;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.Objects;

public class RBCPotionEffectS implements IMessageHandler<RBCPotionEffectS, IMessage>, IMessage
{
    public int id;
    public int level;
    public RBCPotionEffectS(){}
    public RBCPotionEffectS(int effectID,int level)
    {
        this.id = effectID;
        this.level = level;
    }

    @Override
    public IMessage onMessage(RBCPotionEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        PotionEffect effect = new PotionEffect(Objects.requireNonNull(Potion.getPotionById(message.id)),9999999, message.level);
        playerMP.addPotionEffect(effect);
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        this.id = buf.readInt();
        this.level = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(this.id);
        buf.writeInt(this.level);
    }
}
