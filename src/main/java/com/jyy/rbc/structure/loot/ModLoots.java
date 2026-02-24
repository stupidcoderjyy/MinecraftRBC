package com.jyy.rbc.structure.loot;

import com.jyy.rbc.Init.ModItems;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class ModLoots
{
    public static Loot BREAD,WHEAT,OAK,WOOD_PLANKS,EMERALD,APPLE,EMPTY,DIAMOND,S_MANA_SHARD,IRON_INGOT,OBSIDIAN,
                       GOLD_INGOT,IRON_SWORD,IRON_PICKAXE,IRON_SHOVEL;

    public static void init()
    {
        BREAD = new Loot(Items.BREAD);
        WHEAT = new Loot(Items.WHEAT);
        OAK = new Loot(Item.getItemFromBlock(Blocks.LOG));
        WOOD_PLANKS = new Loot(Item.getItemFromBlock(Blocks.PLANKS));
        EMERALD = new Loot(Items.EMERALD);
        APPLE = new Loot(Items.APPLE);
        DIAMOND = new Loot(Items.DIAMOND);
        S_MANA_SHARD = new Loot(ModItems.MANA_SHARD);
        EMPTY = new Loot(Items.AIR);
        IRON_INGOT = new Loot(Items.IRON_INGOT);
        OBSIDIAN = new Loot(Item.getItemFromBlock(Blocks.OBSIDIAN));
        GOLD_INGOT = new Loot(Items.GOLD_INGOT);
        IRON_SWORD = new Loot(Items.IRON_SWORD);
        IRON_PICKAXE = new Loot(Items.IRON_PICKAXE);
        IRON_SHOVEL = new Loot(Items.IRON_SHOVEL);

    }

}
