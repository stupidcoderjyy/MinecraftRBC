package com.jyy.rbc.card.basic;

import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBasicSkill;
import com.jyy.rbc.card.IBasicSkillCard;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public class CardBSMana extends CardBasicSkill implements IBasicSkillCard
{

    public CardBSMana(int id)
    {
        super("bs_mana",4,id);
    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {
        switch (level)
        {
            case 1:
                getData(playerSP).setMana(20);
                break;
            case 2:
                RBCMain.manaCostPara = 5;
                break;
            case 3:
                RBCMain.manaCostPara = 15;
                break;
            case 4:
                RBCMain.manaCostPara = 45;
                break;

        }
    }
}
