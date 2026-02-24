package com.jyy.rbc.card.basic;

import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBasicSkill;
import com.jyy.rbc.card.IBasicSkillCard;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public class CardBSDamage extends CardBasicSkill implements IBasicSkillCard
{

    public CardBSDamage(int id)
    {
        super("bs_damage",4,id);
    }

    @Override
    public void executeBSS(int level, World world, EntityPlayerMP playerMP)
    {
        double damage = 0;
        switch (level)
        {
            case 1:
            case 2:
                damage = 4.0D;
                break;
            case 3:
                damage = 7.0D;
                break;
            case 4:
                damage = 0.0D;
                setAttributeValue(SharedMonsterAttributes.ATTACK_SPEED,playerMP,200.0D);
                break;
        }
        setAttributeValue(SharedMonsterAttributes.ATTACK_DAMAGE,playerMP,getAttributeValue(SharedMonsterAttributes.ARMOR,playerMP) + damage);
    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {
        switch (level)
        {
            case 1:
                RBCMain.damage = 4.0;
                break;
            case 2:
                RBCMain.damage = 8.0D;
            case 3:
                RBCMain.damage = 15.0D;
                break;
            case 4:
                RBCMain.damage = 15.0D;
                RBCMain.attack_speed = 200.0D;
                break;
        }
    }
}
