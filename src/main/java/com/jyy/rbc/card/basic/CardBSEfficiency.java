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
import net.minecraftforge.client.event.ModelBakeEvent;

public class CardBSEfficiency extends CardBasicSkill implements IBasicSkillCard
{

    public CardBSEfficiency(int id)
    {
        super("bs_efficiency",4,id);
    }

    @Override
    public void executeBSS(int level, World world, EntityPlayerMP playerMP)
    {
        double eff = 0;
        switch (level)
        {
            case 1:
                playerMP.addPotionEffect(new PotionEffect(MobEffects.HASTE,999999,0));
                break;
            case 2:
                playerMP.addPotionEffect(new PotionEffect(MobEffects.HASTE,999999,1));
                break;
            case 3:
                playerMP.addPotionEffect(new PotionEffect(MobEffects.LUCK,999999,2));
                break;
            case 4:
                eff = 0.0D;
                playerMP.addPotionEffect(new PotionEffect(MobEffects.NIGHT_VISION,999999,0));
                break;
        }
        setAttributeValue(SharedMonsterAttributes.ARMOR,playerMP,getAttributeValue(SharedMonsterAttributes.ARMOR,playerMP) + eff);
    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {
        switch (level)
        {
            case 1:
                RBCMain.EFFECTS.put(3,0);
                break;
            case 2:
                RBCMain.EFFECTS.setData(3,1);
                break;
            case 3:
                RBCMain.EFFECTS.put(26,2);
                RBCMain.EFFECTS.setData(3,2);

                break;
            case 4:
                RBCMain.EFFECTS.put(16,0);
                RBCMain.EFFECTS.setData(3,3);
                break;
        }
    }
}
