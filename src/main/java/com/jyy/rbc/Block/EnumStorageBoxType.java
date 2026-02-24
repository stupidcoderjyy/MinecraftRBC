package com.jyy.rbc.Block;

public enum EnumStorageBoxType
{
    WOOD("wooden_storage_box",4,4),
    IRON("iron_storage_box",4,6),
    GOLD("golden_storage_box",6,6),
    DIAMOND("diamond_storage_box",6,9),
    ULTIMATE("ultimate_storage_box",6,12);

    protected final String name;
    protected final int slotLines;
    protected final int slotRows;

    public int getSlotLines() { return slotLines; }

    public String getName() { return name; }

    public int getSlotRows() { return slotRows; }

    private EnumStorageBoxType (String name, int lines, int rows)
    {
        this.name = name;
        this.slotLines = lines;
        this.slotRows = rows;
    }
}
