package com.jyy.rbc.structure.loot;

import net.minecraft.item.Item;

public class Loot
{
    private Item item;

    public void setFinalCount(int finalCount)
    {
        this.finalCount = finalCount;
    }

    public int getFinalCount() {
        return finalCount;
    }

    private int finalCount;

    public int getCount() {
        return max_count;
    }

    public Loot setMaxCount(int max_count) {
        this.max_count = max_count;
        return this;
    }

    public Loot setMinCount(int min_count)
    {
        this.min_count = min_count;
        return this;
    }

    public Loot setWeight(int weight) {
        this.weight = weight;
        return this;
    }

    private int max_count = 1;

    public int getMaxCount() {
        return max_count;
    }

    public int getMinCount() {
        return min_count;
    }

    private int min_count = 1;

    public Item getItem() {
        return item;
    }

    public int getWeight() {
        return weight;
    }

    private int weight = 0;

    public Loot(Item item)
    {
        this.item = item;
    }
}
