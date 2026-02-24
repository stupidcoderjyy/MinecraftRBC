package com.jyy.rbc.command;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.NetWork.message.RBCStart;
import com.jyy.rbc.card.CardBasicSkill;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import scala.util.Random;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;

public class CommandRBC extends CommandBase
{
    @Override
    public String getName()
    {
        return "rbc";
    }

    @Override
    public String getUsage(ICommandSender sender)
    {
        return null;
    }

    @Override
    public void execute(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender, String[] args) throws CommandException
    {
        int l = args.length;
        if (l == 1)
        {
            String cmd = args[0];
            switch (cmd)
            {
                case "start":
                    server.getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCStart(RBCStuff.CLIENT_START,server.getCurrentPlayerCount())));
                    for (EntityPlayerMP playerMP : server.getPlayerList().getPlayers())
                    {
                        playerMP.inventory.clear();
                        List<Item> cardList = new ArrayList<>();
                        for (Item item : ModItems.ITEMS)
                        {
                            if (item instanceof CardBasicSkill )
                            {
                                cardList.add(item);
                            }
                        }

                        for (int i = 0 ; i <= 1 ; i ++)
                        {
                            int size = cardList.size();
                            int index = new Random().nextInt(size);
                            playerMP.addItemStackToInventory(new ItemStack(cardList.get(index)));
                        }
                        cardList.clear();
                        playerMP.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(20.0D);
                        playerMP.getEntityAttribute(SharedMonsterAttributes.ARMOR).setBaseValue(0.0D);
                        playerMP.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.699999988079071D);
                        playerMP.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(2.0D);
                        playerMP.getEntityAttribute(SharedMonsterAttributes.ATTACK_SPEED).setBaseValue(4.0D);

                        playerMP.getActivePotionMap().clear();
                        clearServerCapability(playerMP);
                    }
                    break;
                case "end":
                    server.getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerClient(RBCStuff.END)));
                    break;
                case "pass":
                    server.getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerClient(RBCStuff.PASS)));
                    break;
                default:
                    throw new CommandException("ERROR: the parameter '" + args[0] + "' is not valid");
            }
        }
        else
        {
            throw new WrongUsageException("/rbc [String](start/end/pass)");
        }
    }

    public static void clearServerCapability(EntityPlayerMP p)
    {
        RBCData data = p.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        data.fallProtection = false;
    }
}
