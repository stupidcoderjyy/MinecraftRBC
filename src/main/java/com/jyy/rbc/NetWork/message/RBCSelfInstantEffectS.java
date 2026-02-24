package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.RBC.RBCUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.io.IOException;
import java.util.stream.Stream;

public class RBCSelfInstantEffectS implements IMessageHandler<RBCSelfInstantEffectS, IMessage>, IMessage
{
    public int id;
    public RBCSelfInstantEffectS(){}
    public RBCSelfInstantEffectS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCSelfInstantEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        World world = playerMP.getServerWorld();
        world.getMinecraftServer().addScheduledTask(()-> {
            try
            {
                RBCUtil.getCardFromID(message.id).executeS(world,playerMP);
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });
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
