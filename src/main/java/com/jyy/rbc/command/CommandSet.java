package com.jyy.rbc.command;


import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.NetWork.message.RBCConfig;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.RBC.RBCUtil;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

/**
 * This command is intended for changing game data
 */
public class CommandSet extends CommandBase
{

    @Override
    public String getName()
    {
        return "rbcset";
    }

    @Override
    public String getUsage(ICommandSender sender)
    {
        return null;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException
    {
        int l = args.length;

        switch (l)
        {
            case 1:
                String type = args[0];
                if (type.equals("default"))
                {
                    setData(server,7,1);
                }
                else
                {
                    throw new CommandException("Usage: /rbcset [int limit] [int dif] or /rbcset default");
                }

                String[] msg = new String[]{"======== Random Block Challenge ========","CONFIGURED : START_ROUND = 1   TIME_LIMIT = 7 min","========================================"};
                for (String message : msg)
                {
                    server.getPlayerList().sendMessage(RBCUtil.getBoldText(message, TextFormatting.GOLD));
                }


                return;
            case 2:
                int startRound = Integer.parseInt(args[0]);
                int minuteLimit = Integer.parseInt(args[1]);
                if (startRound <= 0) throw new CommandException("ERROR: invalid start round (no less than 1)");
                if (minuteLimit <= 0 || minuteLimit >= 20) throw new CommandException("ERROR: invalid time limit (1 to 20 min)");

                setData(server,minuteLimit,startRound);
                String[] msg2 = new String[]{"======== Random Block Challenge ========","CONFIGURED : START_ROUND = " + startRound + "  TIME_LIMIT = " + minuteLimit + " min","========================================"};
                for (String message : msg2)
                {
                    server.getPlayerList().sendMessage((new TextComponentString(message)).setStyle(new Style().setBold(true).setColor(TextFormatting.GOLD)));
                }
                return;
        }
        throw new CommandException("Usage: /rbcset [int limit] [int dif] or /rbcset default");

    }

    private static void setData(MinecraftServer server,int minuteLimit,int startRound)
    {
        server.getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCConfig(minuteLimit,startRound)));
    }
}
