package com.jyy.rbc.card.basic;

import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBasicSkill;
import com.jyy.rbc.card.IBasicSkillCard;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class CardBSLife extends CardBasicSkill implements IBasicSkillCard
{

    public CardBSLife(int id)
    {
        super("bs_life",4,id);
    }


    @Override
    public void executeBSS(int level, World world, EntityPlayerMP playerMP)
    {
        double eff = 0;
        switch (level)
        {
            case 1:
                eff = 4;
                playerMP.addPotionEffect(new PotionEffect(MobEffects.ABSORPTION,999999,4));
                break;
            case 2:
                eff = 6;
                playerMP.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE,999999,0));
                break;
            case 3:
                eff = 10;
                break;
            case 4:
                eff = 10;
                playerMP.addPotionEffect(new PotionEffect(MobEffects.REGENERATION,999999,0));
                break;
        }
        setAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP,getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP) + eff);

    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {
        switch (level)
        {
            case 1:
                RBCMain.max_health = 4;

                break;
            case 2:
                RBCMain.max_health = 10;
                RBCMain.EFFECTS.put(11,0);
                break;
            case 3:
                RBCMain.max_health = 20;
                break;
            case 4:
                RBCMain.max_health = 30;
                RBCMain.EFFECTS.put(10,0);
                break;
        }
    }
}
