package com.jyy.rbc.NetWork;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.Gui.GuiHandler;
import com.jyy.rbc.Util.Reference;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLEventChannel;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;


public class NetWorkRegistryHandler
{
    public static void register()
    {
        NetworkRegistry.INSTANCE.registerGuiHandler(Reference.MOD_ID,new GuiHandler());


    }



    public static class Power
    {
        private static final String DATA = "RBC_GAME_DATA";
        private static final FMLEventChannel CHANNEL_DATA = NetworkRegistry.INSTANCE.newEventDrivenChannel(DATA);

        @SubscribeEvent
        public static void onServerCustomPacket(FMLNetworkEvent.ServerCustomPacketEvent event)
        {
            ByteBuf buf = event.getPacket().payload();
            EntityPlayerMP playerMP = ((NetHandlerPlayServer)event.getHandler()).player;
            MinecraftServer server = playerMP.getServer();
            playerMP.getServerWorld().addScheduledTask(() ->
            {
                LogManager.getLogger().info("server");
                if (event.getPacket().channel().equals(DATA))
                {
                    int round = buf.readInt(), tickLeft = buf.readInt(), messageMeta = buf.readInt(), secondLimit = buf.readInt(), startRound = buf.readInt();
                    RBCData data = playerMP.getCapability(CapabilityRegistryHandler.RBC_DATA, null);
                    data.setMessageMeta(messageMeta);
                    data.setStartRound(startRound);
                    data.setTickLeft(tickLeft);
                    data.setSecondLimit(secondLimit);
                    data.setGameRound(round);

                }
            }
            );
        }


        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public static void onClientCustomPacket(FMLNetworkEvent.ClientCustomPacketEvent event)
        {
            ByteBuf buf = event.getPacket().payload();
            Minecraft mc = Minecraft.getMinecraft();
            mc.addScheduledTask(() ->
            {
                if (event.getPacket().channel().equals(DATA))
                {
                    int round = buf.readInt(), tickLeft = buf.readInt(), messageMeta = buf.readInt(), secondLimit = buf.readInt(), startRound = buf.readInt();
                    RBCData data = mc.player.getCapability(CapabilityRegistryHandler.RBC_DATA, null);
                    data.setMessageMeta(messageMeta);
                    data.setStartRound(startRound);
                    data.setTickLeft(tickLeft);
                    data.setSecondLimit(secondLimit);
                    data.setGameRound(round);
                }
            });
        }

        @SideOnly(Side.CLIENT)
        public static void sendServerPacket(EntityPlayerSP player)
        {
            PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
            RBCData data = player.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
            buf.writeInt(data.getGameRound());
            buf.writeInt(data.getTickLeft());
            buf.writeInt(data.getMessageMeta());
            buf.writeInt(data.getSecondLimit());
            buf.writeInt(data.getStartRound());
            CHANNEL_DATA.sendToServer(new FMLProxyPacket(buf,DATA));
        }


        public static void sendClientPacket(EntityPlayerMP player)
        {
            PacketBuffer buf = new PacketBuffer(Unpooled.buffer());
            RBCData data = player.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
            buf.writeInt(data.getGameRound());
            buf.writeInt(data.getTickLeft());
            buf.writeInt(data.getMessageMeta());
            buf.writeInt(data.getSecondLimit());
            buf.writeInt(data.getStartRound());
            CHANNEL_DATA.sendTo(new FMLProxyPacket(buf, DATA),player);
        }
    }
}
