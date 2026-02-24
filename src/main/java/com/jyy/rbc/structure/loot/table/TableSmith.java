package com.jyy.rbc.structure.loot.table;

import com.jyy.rbc.structure.loot.ModLoots;

import java.util.Random;

public class TableSmith extends LootTable
{
    public TableSmith(Random random)
    {
        super(1, 16, random);
    }

    @Override
    public void initLootTable()
    {
        addLoot(ModLoots.S_MANA_SHARD.setWeight(6).setMaxCount(3));
        addLoot(ModLoots.EMERALD.setWeight(1));
        addLoot(ModLoots.APPLE.setWeight(5).setMaxCount(2));
        addLoot(ModLoots.DIAMOND.setWeight(1).setMaxCount(2));
        addLoot(ModLoots.OBSIDIAN.setWeight(2).setMaxCount(3));
        addLoot(ModLoots.IRON_PICKAXE.setWeight(2));
        addLoot(ModLoots.IRON_SWORD.setWeight(2));
        addLoot(ModLoots.IRON_INGOT.setWeight(2).setMaxCount(3));
        addLoot(ModLoots.IRON_SHOVEL.setWeight(2));
        addLoot(ModLoots.GOLD_INGOT.setWeight(1).setMaxCount(2));
        addLoot(ModLoots.EMPTY.setWeight(Math.round(3.0F * getTotalLoots())));

    }
}
