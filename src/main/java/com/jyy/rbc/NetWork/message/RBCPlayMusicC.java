package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.RBCStuff;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class RBCPlayMusicC implements IMessageHandler<RBCPlayMusicC, IMessage>, IMessage
{
    public int musicID;
    public RBCPlayMusicC(){}

    public RBCPlayMusicC(int id)
    {
        this.musicID = id;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(RBCPlayMusicC message, MessageContext ctx)
    {
        EntityPlayerSP playerSP = Minecraft.getMinecraft().player;
        RBCData data = playerSP.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        assert data != null;
        data.setMusic_id(message.musicID);
        data.setMessageMeta(7);
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        musicID = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(musicID);
    }
}
