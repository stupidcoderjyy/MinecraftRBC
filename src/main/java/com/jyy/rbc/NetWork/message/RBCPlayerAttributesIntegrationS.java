package com.jyy.rbc.NetWork.message;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class RBCPlayerAttributesIntegrationS implements IMessageHandler<RBCPlayerAttributesIntegrationS, IMessage>, IMessage
{
    public double knockBack_resistance;
    public double movement_speed;
    public double damage;
    public double attack_speed;
    public double armor;
    public double armor_toughness;
    public double luck;
    public double max_health;

    public RBCPlayerAttributesIntegrationS(){}

    public RBCPlayerAttributesIntegrationS(double knockBack_resistance, double movement_speed, double damage, double attack_speed, double armor, double armor_toughness, double luck,double max_health)
    {
        this.knockBack_resistance = knockBack_resistance;
        this.movement_speed = movement_speed;
        this.damage = damage;
        this.attack_speed = attack_speed;
        this.armor = armor;
        this.armor_toughness = armor_toughness;
        this.luck = luck;
        this.max_health = max_health;
    }

    @Override
    public IMessage onMessage(RBCPlayerAttributesIntegrationS message, MessageContext ctx)
    {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        setAttributeValue(SharedMonsterAttributes.KNOCKBACK_RESISTANCE,playerMP,message.knockBack_resistance + getAttributeValue(SharedMonsterAttributes.KNOCKBACK_RESISTANCE,playerMP));
        setAttributeValue(SharedMonsterAttributes.MOVEMENT_SPEED,playerMP,message.movement_speed + getAttributeValue(SharedMonsterAttributes.MOVEMENT_SPEED,playerMP));
        setAttributeValue(SharedMonsterAttributes.ATTACK_DAMAGE,playerMP,message.damage + getAttributeValue(SharedMonsterAttributes.ATTACK_DAMAGE,playerMP));
        setAttributeValue(SharedMonsterAttributes.ATTACK_SPEED,playerMP,message.attack_speed + getAttributeValue(SharedMonsterAttributes.ATTACK_SPEED,playerMP));
        setAttributeValue(SharedMonsterAttributes.ARMOR,playerMP,message.armor + getAttributeValue(SharedMonsterAttributes.ARMOR,playerMP));
        setAttributeValue(SharedMonsterAttributes.ARMOR_TOUGHNESS,playerMP,message.armor_toughness + getAttributeValue(SharedMonsterAttributes.ARMOR_TOUGHNESS,playerMP));
        setAttributeValue(SharedMonsterAttributes.LUCK,playerMP,message.luck + getAttributeValue(SharedMonsterAttributes.LUCK,playerMP));
        setAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP,message.max_health + getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP));

        return null;

    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        knockBack_resistance = buf.readDouble();
        movement_speed = buf.readDouble();
        damage = buf.readDouble();
        attack_speed = buf.readDouble();
        armor = buf.readDouble();
        armor_toughness = buf.readDouble();
        luck = buf.readDouble();
        max_health = buf.readDouble();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeDouble(knockBack_resistance);
        buf.writeDouble(movement_speed);
        buf.writeDouble(damage);
        buf.writeDouble(attack_speed);
        buf.writeDouble(armor);
        buf.writeDouble(armor_toughness);
        buf.writeDouble(luck);
        buf.writeDouble(max_health);
    }

    public static double getAttributeValue(IAttribute attributes, EntityPlayer player)
    {
        return player.getEntityAttribute(attributes).getBaseValue();
    }

    public static void setAttributeValue(IAttribute attributes,EntityPlayer player,double value)
    {
        player.getEntityAttribute(attributes).setBaseValue(value);
    }
}
