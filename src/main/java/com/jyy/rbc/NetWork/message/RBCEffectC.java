package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class RBCEffectC implements IMessageHandler<RBCEffectC, IMessage>, IMessage
{
    public int cardID;
    public RBCEffectC(){}

    public RBCEffectC(int id)
    {
        this.cardID = id;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(RBCEffectC message, MessageContext ctx)
    {
        EntityPlayerSP playerSP = Minecraft.getMinecraft().player;
        RBCData data = playerSP.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        assert data != null;
        data.setCardToBeProcessed(message.cardID);
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        cardID = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(cardID);
    }
}
