package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.io.IOException;

public class CardGoodExchange extends CardBase implements ICardExecutable
{
    public CardGoodExchange(int id)
    {
        super("good_exchange", 6, 1.0F, 1, 0, false, EnumCardRarity.EPIC, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        int counts = 0;
        for (ItemStack stack : playerSP.inventory.mainInventory)
        {
            if (stack.getItem().equals(Items.DIAMOND) || stack.getItem().equals(Items.EMERALD))
            {
                counts = counts + stack.getCount();
                stack.setCount(0);
            }
        }
        int addedHealth = Math.round(counts / 4.0F);
        RBCMain.max_health = Math.min(addedHealth + RBCMain.max_health, 50.0D);
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        int counts = 0;
        for (ItemStack stack : playerMP.inventory.mainInventory)
        {
            if (stack.getItem().equals(Items.DIAMOND) || stack.getItem().equals(Items.EMERALD))
            {
                counts = counts + stack.getCount();
                stack.setCount(0);
            }
        }
        int addedHealth = Math.round(counts / 4.0F);
        double original = getAttributeValue(SharedMonsterAttributes.MAX_HEALTH,playerMP);
        setAttributeValue(SharedMonsterAttributes.MAX_HEALTH, playerMP, Math.min(addedHealth + original, 50.0D));
    }
}
