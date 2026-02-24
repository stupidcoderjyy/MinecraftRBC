package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.RBC.RBCUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class RBCMusicS implements IMessageHandler<RBCMusicS, IMessage>, IMessage
{
    public int id;
    public RBCMusicS(){}
    public RBCMusicS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCMusicS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        World world = playerMP.getServerWorld();
        world.getMinecraftServer().getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCPlayMusicC(message.id)));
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
