package com.jyy.rbc.RBC;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.card.CardBase;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;


public class RBCUtil
{
    public static void endGameAndClearData(RBCData data)
    {
        data.setMessageMeta(-2);
        data.setGameRound(0);
        data.setWait(0);
        data.setTickLeft(0);
    }

    @SideOnly(Side.CLIENT)
    public static TextComponentString getBoldText(String text,TextFormatting color)
    {
        return (TextComponentString) (new TextComponentString(text)).setStyle(new Style().setBold(true).setColor(color));
    }

    public static CardBase getCardFromID(int id)
    {
        return ModItems.CARDS.get(id);
    }
}
