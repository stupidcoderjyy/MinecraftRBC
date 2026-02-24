package com.jyy.rbc.RBC;


import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.apache.logging.log4j.LogManager;

import java.util.ArrayList;
import java.util.List;

public class RBCOre
{
    private int num;
    private final Block block;

    public static RBCOre IRON,GOLD,REDSTONE,LAPIS,EMERALD,DIAMOND,EMPTY;

    public static final List<RBCOre> RENDER_LIST = new ArrayList<>();
    public void setNum(int num) { this.num = num; }

    public int getNum() { return num; }

    public Block getBlock() { return block; }

    public RBCOre(Block block, int num)
    {
        this.num = num;
        this.block = block;
    }

    public RBCOre(Block block)
    {
        this.block = block;
        this.num = 0;
    }

    public RBCOre()
    {
        this.block = Blocks.AIR;
    }

    public static void init()
    {
        IRON = new RBCOre(Blocks.IRON_ORE);
        GOLD = new RBCOre(Blocks.GOLD_ORE);
        LAPIS = new RBCOre(Blocks.LAPIS_ORE);
        REDSTONE = new RBCOre(Blocks.REDSTONE_ORE);
        DIAMOND = new RBCOre(Blocks.DIAMOND_ORE);
        EMERALD = new RBCOre(Blocks.EMERALD_ORE);
        EMPTY = new RBCOre();
    }

    public static RBCOre getOreFromBlock(Block block)
    {
        if (block == IRON.getBlock())
        {
            return IRON;
        }
        else if (block == GOLD.getBlock())
        {
            return GOLD;
        }
        else if (block == REDSTONE.getBlock())
        {
            return REDSTONE;
        }
        else if (block == LAPIS.getBlock())
        {
            return LAPIS;
        }
        else if (block == DIAMOND.getBlock())
        {
            return DIAMOND;
        }
        else if (block == EMERALD.getBlock())
        {
            return EMERALD;
        }
        return EMPTY;
    }

    public static List<RBCOre> setRenderList()
    {
        RENDER_LIST.clear();
        if (IRON.getNum() != 0)
        {
            RENDER_LIST.add(IRON);

        }
        if (GOLD.getNum() != 0)
        {
            RENDER_LIST.add(GOLD);
        }
        if (REDSTONE.getNum() != 0)
        {
            RENDER_LIST.add(REDSTONE);
        }
        if (LAPIS.getNum() != 0)
        {
            RENDER_LIST.add(LAPIS);
        }
        if (DIAMOND.getNum() != 0)
        {
            RENDER_LIST.add(DIAMOND);
        }
        if (EMERALD.getNum() != 0)
        {
            RENDER_LIST.add(EMERALD);
        }
        return RENDER_LIST;
    }

    public static void clearNum()
    {
        IRON.setNum(0);
        GOLD.setNum(0);
        LAPIS.setNum(0);
        REDSTONE.setNum(0);
        DIAMOND.setNum(0);
        EMERALD.setNum(0);
    }

    private static void log(String string)
    {
        LogManager.getLogger().info(string);
    }
}


