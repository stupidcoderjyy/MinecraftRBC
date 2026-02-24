package com.jyy.rbc.structure.loot;

public enum EnumLootType
{
    WOODEN_STORAGE_BOX(16),
    NULL(0);

    public int maxSlots;

    EnumLootType(int maxSlots)
    {
        this.maxSlots = maxSlots;
    }
}
