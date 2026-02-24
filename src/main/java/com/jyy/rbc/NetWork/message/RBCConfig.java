package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.RBCStuff;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class RBCConfig implements IMessageHandler<RBCConfig, IMessage>, IMessage
{
    public int minuteLimit;
    public int startRound;
    public RBCConfig(){}

    public RBCConfig(int minLimit, int startRound)
    {
        this.startRound = startRound;
        this.minuteLimit = minLimit;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        startRound = buf.readInt();
        minuteLimit = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(startRound);
        buf.writeInt(minuteLimit);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(RBCConfig message, MessageContext ctx)
    {
        Minecraft mc = Minecraft.getMinecraft();
        mc.addScheduledTask(()->
        {
            RBCData data = mc.player.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
            assert data != null;
            data.setStartRound(message.startRound);
            data.setSecondLimit(message.minuteLimit * 60);
        });
        return null;
    }
}
