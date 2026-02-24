package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.RBC.RBCMain;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class RBCStart implements IMessageHandler<RBCStart, IMessage>, IMessage
{
    private int meta;
    private int playerNum;
    public RBCStart(){}

    public RBCStart(RBCStuff stuff,int playerNum)
    {
        this.meta = stuff.meta;
        this.playerNum = playerNum;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        meta = buf.readInt();
        playerNum = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeInt(meta);
        buf.writeInt(playerNum);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(RBCStart message, MessageContext ctx)
    {
        Minecraft mc = Minecraft.getMinecraft();
        mc.addScheduledTask(()-> RBCMessage.doClientStuff(message.meta,mc.player,ctx));
        RBCMain.isMutiPlayerMode = message.playerNum > 1;
        return null;
    }
}
