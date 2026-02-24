package com.jyy.rbc.NetWork.message.bscard;

import com.jyy.rbc.card.CardBasicSkill;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class BSClearTags implements IMessageHandler<BSClearTags, IMessage>, IMessage
{
    public BSClearTags(){}

    @Override
    public IMessage onMessage(BSClearTags message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        for (ItemStack stack1: playerMP.inventory.mainInventory)
        {
            if (stack1.getItem() instanceof CardBasicSkill && stack1.hasTagCompound())
            {
                stack1.getTagCompound().removeTag("not_activated");
                break;
            }
        }
        return null;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {

    }

    @Override
    public void toBytes(ByteBuf buf)
    {

    }
}
