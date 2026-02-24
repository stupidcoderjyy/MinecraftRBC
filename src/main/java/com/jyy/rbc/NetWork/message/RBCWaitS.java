package com.jyy.rbc.NetWork.message;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import org.apache.logging.log4j.LogManager;

public class RBCWaitS implements IMessageHandler<RBCWaitS, IMessage>, IMessage
{
    public RBCWaitS(){}

    @Override
    public IMessage onMessage(RBCWaitS message, MessageContext ctx)
    {
        RBCMessage.doServerStuff(7,ctx.getServerHandler().player, ctx);
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf) {

    }

    @Override
    public void toBytes(ByteBuf buf) {

    }
}
