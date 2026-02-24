package com.jyy.rbc.NetWork.message;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.stream.Stream;

public class RBCEffectServerSenderS implements IMessageHandler<RBCEffectServerSenderS, IMessage>, IMessage
{
    public int id;
    public RBCEffectServerSenderS(){}
    public RBCEffectServerSenderS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCEffectServerSenderS message, MessageContext ctx)
    {
        World world = ctx.getServerHandler().player.getServerWorld();
        Stream<EntityPlayer> playerStream = world.playerEntities.stream();
        if (world.playerEntities.size() == 2)
        {
            playerStream.filter(p -> !p.getName().equals(ctx.getServerHandler().player.getName())).forEach((EntityPlayer p) ->
            {
                ((EntityPlayerMP)p).connection.sendPacket(RBCMessage.INSTANCE.getPacketFrom(new RBCEffectC(message.id)));
                p.sendMessage(new TextComponentString("successfully sent the effect msg to " + p.getName()));
            });
        }
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        this.id = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(this.id);
    }
}
