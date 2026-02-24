package com.jyy.rbc.card;

import net.minecraft.util.text.TextFormatting;

public enum EnumCardRarity
{
    COMMON(0,TextFormatting.WHITE),
    RARE(1,TextFormatting.AQUA),
    EPIC(2,TextFormatting.LIGHT_PURPLE),
    LEGENDARY(3,TextFormatting.GOLD),
    CREATIVE_ONLY(4,TextFormatting.GREEN);

    private int level;
    private TextFormatting renderColor;

    EnumCardRarity(int level, TextFormatting renderColor)
    {
        this.level = level;
        this.renderColor = renderColor;
    }

    public int getLevel() { return level; }

    public TextFormatting getRenderColor() { return renderColor; }
}
