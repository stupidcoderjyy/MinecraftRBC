package com.jyy.rbc.structure;

import net.minecraft.block.Block;

public class MBS
{
    public boolean loot;
    private int stateMeta;
    private Block block;

    public MBS setLoot(boolean loot)
    {
        this.loot = loot;
        return this;
    }

    public MBS setMeta(int stateMeta)
    {
        MBS instance = this.instance();
        instance.block = this.getBlock();
        instance.stateMeta = stateMeta;
        return instance;
    }
    public int getStateMeta() {
        return stateMeta;
    }

    public Block getBlock() {
        return block;
    }


    public MBS(Block block,int meta,boolean loot)
    {
        this.stateMeta = meta;
        this.block = block;
        this.loot = false;
    }

    public MBS(Block block,int stateMeta)
    {
        this(block,stateMeta,false);
    }

    public MBS(Block block)
    {
        this(block,0);
    }

    public MBS instance()
    {
        return new MBS(this.getBlock(),this.getStateMeta());
    }


}
