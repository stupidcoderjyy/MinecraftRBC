package com.jyy.rbc.NetWork.message;

import com.jyy.rbc.card.CardBasicSkill;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class RBCClearSkillEffectS implements IMessageHandler<RBCClearSkillEffectS, IMessage>, IMessage
{
    public int id;
    public RBCClearSkillEffectS(){}
    public RBCClearSkillEffectS(int id)
    {
        this.id = id;
    }

    @Override
    public IMessage onMessage(RBCClearSkillEffectS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        CardBasicSkill.getFromID(message.id).clearEffectsS(playerMP.world,playerMP);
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
