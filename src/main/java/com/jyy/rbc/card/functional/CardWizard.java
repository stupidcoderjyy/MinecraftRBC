package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.io.IOException;

public class CardWizard extends CardBase implements ICardExecutable
{
    public CardWizard(int id)
    {
        super("wizard", 3, 2.0F, 0, 15, false, EnumCardRarity.COMMON, 0, id);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        double maxHealth = getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerSP);
        if (maxHealth > 2)
        {
            RBCMain.max_health = RBCMain.max_health - 2.0D;
            sendPacketToServer(new RBCSelfInstantEffectS(getId()), world);
        }
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        double maxHealth = getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP);
        setAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP,maxHealth - 2);
        ((CardBase)ModItems.LOOT_BAG).giveStacks(1,playerMP);
    }

}
