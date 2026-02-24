package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardLootBag extends CardBase implements ICardExecutable
{

    private Item card;

    public CardLootBag(int id)
    {
        super("loot_bag",8, 0.8F, 0, 10, false, EnumCardRarity.LEGENDARY, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP)
    {
        List<Item> loots = new ArrayList<>();
        for (int row = 0 ; row <= 2 ; row ++)
        {
            double i = Math.random();
            if (i <= 0.8)
            {
                ModItems.ITEMS.stream().filter(c -> c instanceof CardBase).filter(c -> ((CardBase)c).getRarity() == EnumCardRarity.COMMON).forEach(loots::add);
            }
            else if (i <= 0.9)
            {
                ModItems.ITEMS.stream().filter(c -> c instanceof CardBase).filter(c -> ((CardBase)c).getRarity() == EnumCardRarity.RARE).forEach(loots::add);
            }
            else if (i <= 0.97)
            {
                ModItems.ITEMS.stream().filter(c -> c instanceof CardBase).filter(c -> ((CardBase)c).getRarity() == EnumCardRarity.EPIC).forEach(loots::add);
            }
            else
            {
                ModItems.ITEMS.stream().filter(c -> c instanceof CardBase).filter(c -> ((CardBase)c).getRarity() == EnumCardRarity.LEGENDARY).forEach(loots::add);
            }
            card = loots.get(new Random().nextInt(loots.size()));
            Item realItem = Item.getByNameOrId(card.getRegistryName().toString());
            playerMP.addItemStackToInventory(new ItemStack(realItem));
            loots.clear();
        }
    }
}
