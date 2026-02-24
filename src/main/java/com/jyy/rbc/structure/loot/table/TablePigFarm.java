package com.jyy.rbc.structure.loot.table;

import com.jyy.rbc.structure.loot.ModLoots;

import java.util.Random;

public class TablePigFarm extends LootTable
{

    public TablePigFarm(Random random)
    {
        super(1, 16, random);
    }

    @Override
    public void initLootTable()
    {
        addLoot(ModLoots.BREAD.setWeight(20).setMaxCount(3));
        addLoot(ModLoots.DIAMOND.setWeight(1).setMaxCount(2));
        addLoot(ModLoots.OAK.setWeight(20).setMaxCount(2));
        addLoot(ModLoots.EMERALD.setWeight(3));
        addLoot(ModLoots.APPLE.setWeight(20).setMaxCount(3));
        addLoot(ModLoots.S_MANA_SHARD.setWeight(30).setMaxCount(2));
        addLoot(ModLoots.WHEAT.setWeight(20).setMaxCount(2));
        addLoot(ModLoots.EMPTY.setWeight(Math.round(1.5F * getTotalLoots())));
    }
}
