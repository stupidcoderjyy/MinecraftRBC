package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class CardAppleOfGod extends CardBase implements ICardExecutable
{
    public CardAppleOfGod(int id)
    {
        super("apple_of_god", 4, 0.4F, 0, 75, true, EnumCardRarity.LEGENDARY, 0, id);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        double maxHealth = getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerSP);
        if (RBCMain.USED_CARDS.size() >= 25)
        {
            RBCMain.max_health = Math.min(RBCMain.max_health + 20.0D,30.0D);
            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCSelfInstantEffectS(getId())));
        }
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP)
    {
        playerMP.addItemStackToInventory(new ItemStack(Items.TOTEM_OF_UNDYING,2));
        playerMP.addItemStackToInventory(new ItemStack(Items.GOLDEN_APPLE,2,1));
        setAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP,Math.min(getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP) + 20.0D,50.0D));
        playerMP.addPotionEffect(new PotionEffect(MobEffects.REGENERATION,99999,2));
    }


    @Override
    public void executeRebornS(World world, EntityPlayerMP playerMP)
    {
        playerMP.addPotionEffect(new PotionEffect(MobEffects.REGENERATION,99999,1));
    }
}
