package com.jyy.rbc.structure.loot.table;


import com.jyy.rbc.structure.loot.Loot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class LootTable
{
    private int row;
    private int totalSlots;
    private Random random;
    public final List<Loot> LOOTS = new ArrayList<>();

    public LootTable(int row,int totalSlots,Random random)
    {
        this.row = row;
        this.totalSlots = totalSlots;
        this.random = random;
    }

    public void initLootTable(){}

    public void addLoot(Loot loot)
    {
        LOOTS.add(loot);
    }

    public void clear()
    {
        LOOTS.clear();
    }


    /**
     * This method is used to loot a single time according to the loot table
     *
     * @return the loot result
     */
    public Loot simpleLoot(long seed)
    {
        List<Loot> LISTS_WAITED_TO_HANDLE = new ArrayList<>();
        this.LOOTS.forEach(l ->
        {
            int weight = l.getWeight();
            for (int i = 1 ; i <= weight ; i ++)
            {
                LISTS_WAITED_TO_HANDLE.add(l);
            }
        });

        int i = LISTS_WAITED_TO_HANDLE.size();
        scala.util.Random random1 = new scala.util.Random();
        Loot loot = LISTS_WAITED_TO_HANDLE.get(random1.nextInt(i));
        int count = loot.getMinCount() + random1.nextInt(loot.getMaxCount() - loot.getMinCount() + 1);

        loot.setFinalCount(count);
        LISTS_WAITED_TO_HANDLE.clear();
        return loot;
    }

    public int getTotalLoots()
    {
        int total = 0;
        for (Loot l : LOOTS)
        {
            total = total + l.getWeight();
        }
        return total;
    }
}
