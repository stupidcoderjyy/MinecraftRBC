package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;

import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import scala.util.Random;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CardPlagiarizer extends CardBase implements ICardExecutable
{
    public CardPlagiarizer(int id)
    {
        super("plagiarizer", 6, 0.6F, 0, 50, false, EnumCardRarity.EPIC, 0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
    }


    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        if (Objects.requireNonNull(world.getMinecraftServer()).getCurrentPlayerCount() == 2)
        {
            List<ItemStack> inventory = playerMP.inventory.mainInventory;
            List<CardBase> cards = new ArrayList<>();
            for (ItemStack stack : inventory)
            {
                Item item = stack.getItem();
                if (item instanceof CardBase)
                {
                    cards.add((CardBase) item);
                }
            }

            if (cards.size() != 0)
            {
                int i = new Random().nextInt(cards.size());
                CardBase targetCard = cards.get(i);
                world.playerEntities.stream().filter(p -> !p.getName().equals(playerMP.getName())).forEach(p ->targetCard.giveStacks(1, (EntityPlayerMP) p));
                for (ItemStack stack : inventory)
                {
                    Item item = stack.getItem();
                    if (item.getUnlocalizedName().equals(targetCard.getUnlocalizedName()))
                    {
                        stack.shrink(1);
                        cards.clear();
                        return;
                    }
                }
            }
            else
            {
                world.playerEntities.stream().filter(p -> !p.getName().equals(playerMP.getName())).forEach(p -> ((CardBase) ModItems.LOOT_BAG).giveStacks(1, (EntityPlayerMP) p));
            }
        }
    }

}
