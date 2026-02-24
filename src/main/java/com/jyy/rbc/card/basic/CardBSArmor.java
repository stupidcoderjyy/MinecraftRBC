package com.jyy.rbc.card.basic;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBasicSkill;
import com.jyy.rbc.card.IBasicSkillCard;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class CardBSArmor extends CardBasicSkill implements IBasicSkillCard
{

    public CardBSArmor(int id)
    {
        super("bs_armor",4,id);
    }

    @Override
    public void executeBSS(int level, World world, EntityPlayerMP playerMP)
    {
        double armor = 0;
        switch (level)
        {
            case 1:
                armor = 2.0D;
                break;
            case 2:
                armor = 5.0D;
                break;
            case 3:
                RBCData data = playerMP.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
                assert data != null;
                data.fallProtection = true;
                break;
            case 4:
                armor = 0.0D;
                playerMP.addPotionEffect(new PotionEffect(MobEffects.FIRE_RESISTANCE,99999));
                break;
        }
        setAttributeValue(SharedMonsterAttributes.ARMOR,playerMP,getAttributeValue(SharedMonsterAttributes.ARMOR,playerMP) + armor);
    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {
        switch (level)
        {
            case 1:
                RBCMain.armor = 2.0D;
                break;
            case 2:
                RBCMain.armor = 7.0D;
                break;
            case 3:
                RBCMain.armor = 10.0D;
                break;
            case 4:
                RBCMain.armor = 10.0D;
                RBCMain.EFFECTS.put(12,0);
                break;
        }
    }
}
