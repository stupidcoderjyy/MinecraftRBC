package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.RBC.RBCUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.io.IOException;
import java.util.List;

public class RBCOtherInstantEffectS implements IMessageHandler<RBCOtherInstantEffectS, IMessage>, IMessage
{
    public int id;
    public RBCOtherInstantEffectS(){}
    public RBCOtherInstantEffectS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCOtherInstantEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        World world = playerMP.world;
        String name = playerMP.getName();
        List<EntityPlayer> playerMPS = playerMP.getServerWorld().playerEntities;
        playerMPS.stream().filter(p -> !p.getName().equals(name)).forEach(p -> world.getMinecraftServer().addScheduledTask(()-> {
            try
            {
                RBCUtil.getCardFromID(message.id).executeS(world, (EntityPlayerMP) p);
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        }));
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
