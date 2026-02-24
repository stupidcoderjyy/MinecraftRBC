package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.io.IOException;

public class CardAppleOfSummoner2 extends CardBase implements ICardExecutable
{
    public CardAppleOfSummoner2(int id)
    {
        super("summoner_2", 4, 0.5F, 0, 35, false, EnumCardRarity.RARE, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        if(RBCMain.isMutiPlayerMode)
        {
            sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
        }
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        summon(world,playerMP,1.0D,1.0D);
        summon(world,playerMP,-1.0D,-1.0D);
    }

    private static void summon(World world, EntityPlayerMP playerMP,double deltaX,double deltaZ)
    {
        EntityWitherSkeleton entity1 = new EntityWitherSkeleton(world);
        entity1.setItemStackToSlot(EntityEquipmentSlot.MAINHAND,new ItemStack(Items.IRON_SWORD));
        entity1.setItemStackToSlot(EntityEquipmentSlot.HEAD,new ItemStack(Items.IRON_HELMET));
        entity1.setItemStackToSlot(EntityEquipmentSlot.CHEST,new ItemStack(Items.IRON_CHESTPLATE));
        entity1.setItemStackToSlot(EntityEquipmentSlot.LEGS,new ItemStack(Items.IRON_LEGGINGS));
        entity1.setItemStackToSlot(EntityEquipmentSlot.FEET,new ItemStack(Items.IRON_BOOTS));
        entity1.setPositionAndUpdate(playerMP.posX + deltaX,playerMP.posY ,playerMP.posZ + deltaZ);
        entity1.getEntityAttribute(SharedMonsterAttributes.ARMOR).setBaseValue(6.0D);
        entity1.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(6.0D);
        world.spawnEntity(entity1);
        entity1.onAddedToWorld();
    }
}
