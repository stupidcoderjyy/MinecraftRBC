package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.RBC.RBCUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class RBCSelfRebornEffectS implements IMessageHandler<RBCSelfRebornEffectS, IMessage>, IMessage
{
    public int id;
    public RBCSelfRebornEffectS(){}
    public RBCSelfRebornEffectS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCSelfRebornEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        World world = playerMP.getServerWorld();
        world.getMinecraftServer().addScheduledTask(()-> RBCUtil.getCardFromID(message.id).executeRebornS(world,playerMP));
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
