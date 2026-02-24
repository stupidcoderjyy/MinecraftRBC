package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.NetWork.message.bscard.BSClearTags;
import com.jyy.rbc.RBC.RBCUtil;
import com.jyy.rbc.Util.Reference;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class RBCMessage
{
    // packet registry
    public static final SimpleNetworkWrapper INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MOD_ID);

    private static int messageId = 0;
    public static void register()
    {
        registerMessage(Player.PlayerClient.class, Player.PlayerClient.class,Side.CLIENT);
        registerMessage(Player.PlayerServer.class, Player.PlayerServer.class,Side.SERVER);
        registerMessage(RBCStart.class,RBCStart.class,Side.CLIENT);
        registerMessage(RBCWaitS.class,RBCWaitS.class,Side.SERVER);
        registerMessage(RBCConfig.class,RBCConfig.class,Side.CLIENT);
        registerMessage(RBCEffectC.class,RBCEffectC.class,Side.CLIENT);
        registerMessage(RBCEffectServerSenderS.class, RBCEffectServerSenderS.class,Side.SERVER);
        registerMessage(RBCSelfInstantEffectS.class,RBCSelfInstantEffectS.class,Side.SERVER);
        registerMessage(RBCMusicS.class,RBCMusicS.class,Side.SERVER);
        registerMessage(RBCPlayMusicC.class,RBCPlayMusicC.class,Side.CLIENT);
        registerMessage(RBCSelfRebornEffectS.class,RBCSelfRebornEffectS.class,Side.SERVER);
        registerMessage(RBCOtherInstantEffectS.class,RBCOtherInstantEffectS.class,Side.SERVER);
        registerMessage(RBCPlayerAttributesIntegrationS.class,RBCPlayerAttributesIntegrationS.class,Side.SERVER);
        registerMessage(RBCClearSkillEffectS.class,RBCClearSkillEffectS.class,Side.SERVER);
        registerMessage(RBCPotionEffectS.class,RBCPotionEffectS.class,Side.SERVER);
        registerMessage(RBCBSEffectS.class,RBCBSEffectS.class,Side.SERVER);
        registerMessage(BSClearTags.class,BSClearTags.class,Side.SERVER);
    }

    private static <REQ extends IMessage, REPLY extends IMessage> void registerMessage(Class<? extends IMessageHandler<REQ, REPLY>> messageHandler, Class<REQ> requestMessageType, Side side)
    {
        INSTANCE.registerMessage(messageHandler, requestMessageType, messageId++, side);
    }

    public static class Player implements IMessage
    {
        private int meta;

        public Player (){}
        public Player(RBCStuff stuff)
        {
            this.meta = stuff.meta;
        }
        @Override
        public void fromBytes(ByteBuf buf)
        {
            meta = buf.readInt();
        }

        @Override
        public void toBytes(ByteBuf buf) { buf.writeInt(meta); }


        public static class PlayerClient extends Player implements IMessageHandler<PlayerClient, IMessage>, IMessage
        {
            public int timeLimit;
            public PlayerClient (RBCStuff stuff)
            {
                super(stuff);
            }

            public PlayerClient (){}

            @Override
            @SideOnly(Side.CLIENT)
            public IMessage onMessage(PlayerClient message, MessageContext ctx)
            {
                Minecraft mc = Minecraft.getMinecraft();
                mc.addScheduledTask(()-> doClientStuff(((Player)message).meta,mc.player,ctx));
                return null;
            }
        }

        /**
         * this message is sent to the server side
         * and is responsible for players-related server stuff
         */
        public static class PlayerServer extends Player implements IMessage,IMessageHandler<PlayerServer, IMessage>
        {
            public PlayerServer() {}

            public PlayerServer (RBCStuff stuff)
            {
                super(stuff);
            }

            @Override
            @SideOnly(Side.SERVER)
            public IMessage onMessage(PlayerServer message, MessageContext ctx)
            {
                ctx.getServerHandler().player.getServer().addScheduledTask(()-> doServerStuff(((Player)message).meta,ctx.getServerHandler().player,ctx));
                return null;
            }
        }
    }

    @SideOnly(Side.SERVER)
    public static void doServerStuff(int meta,EntityPlayer player,MessageContext ctx)
    {
        RBCData data = player.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        assert data != null;
        switch (meta)
        {
            case 1:
                sendToAll(ctx,new Player.PlayerClient(RBCStuff.CLIENT_START));
                break;
            case 6:
                sendToAll(ctx,new Player.PlayerClient(RBCStuff.CLIENT_FAIL));
                data.setMessageMeta(0);
                break;
            case 7:
                sendToAll(ctx,new Player.PlayerClient(RBCStuff.CLIENT_WAIT));
                break;
            case 9:
                sendToAll(ctx,new Player.PlayerClient(RBCStuff.CLIENT_RESTART));
                break;
            case 12:
                sendToAll(ctx,new Player.PlayerClient(RBCStuff.CLIENT_STOP_MUSIC_AND_START));
                break;
            case 16:
                player.inventory.clear();
                break;
        }

    }

    @SideOnly(Side.CLIENT)
    public static void doClientStuff(int meta,EntityPlayer player,MessageContext ctx)
    {
        RBCData data = player.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        assert data != null;
        switch (meta)
        {
            case 1: //START
                break;
            case 2: //CLIENT_START
                data.setMessageMeta(4);
                data.setWait(0);
                break;
            case -1://DEBUG
                data.setMessageMeta(-1);
                break;
            case 3://END
            case 5://FAIL
                RBCUtil.endGameAndClearData(data);
                break;
            case 8://WAIT
                data.setWait(1);
                break;
            case 10://RESTART
                data.setWait(0);
                break;
            case 11://PASS
                if (data.getMessageMeta() == 3)
                {
                    data.setMessageMeta(1);
                }
                else
                {
                    player.sendMessage(new TextComponentString("ERROR: The game has not started").setStyle(new Style().setColor(TextFormatting.RED)));
                }
                break;
            case 12:
                data.setPassiveMusic(1);
                data.setMessageMeta(7);
                break;
            case 13:
                data.setMessageMeta(4);
                break;
            case 14:
                if (data.getMessageMeta() == 8)
                {
                    if (data.getWait() == 0)
                    {
                        data.setMessageMeta(5);
                    }
                    else
                    {
                        data.setMessageMeta(3);
                    }
                }
                break;
            case 15:
                if (data.getMessageMeta() != 0)
                {
                    player.sendMessage(new TextComponentString("client pause"));
                    data.setMessageMeta(8);
                }

        }
    }

    @SideOnly(Side.SERVER)
    private static <T extends IMessage> void sendToAll(MessageContext ctx,T msg)
    {
        ctx.getServerHandler().player.world.getMinecraftServer().getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(msg));
    }
}

