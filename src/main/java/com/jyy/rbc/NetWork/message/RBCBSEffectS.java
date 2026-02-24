package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.RBC.RBCUtil;
import com.jyy.rbc.card.CardBasicSkill;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.io.IOException;

public class RBCBSEffectS implements IMessageHandler<RBCBSEffectS, IMessage>, IMessage
{
    public int id;
    public RBCBSEffectS(){}
    public RBCBSEffectS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCBSEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        World world = playerMP.getServerWorld();
        world.getMinecraftServer().addScheduledTask(()->
        {
            ItemStack stack = ItemStack.EMPTY;
            for (ItemStack stack1 : playerMP.inventory.mainInventory)
            {
                if (stack1.getItem() instanceof CardBasicSkill)
                {
                    stack = stack1;
                    break;
                }
            }
            CardBasicSkill cardBasicSkill = CardBasicSkill.getFromID(message.id);
            cardBasicSkill.executeBSS(CardBasicSkill.getLevel(stack),world,playerMP);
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
