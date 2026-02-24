package com.jyy.rbc.world;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PosHelper
{
    public static int getGroundPosY(World world,int x,int z)
    {
        for (int i = 55 ; i < 125 ; i++ )
        {
            BlockPos pos = new BlockPos(x,i,z);
            Block block = world.getBlockState(pos).getBlock();
            if (block.equals(Blocks.AIR))
            {
                return i;
            }
        }
        return 70;
    }

    public static BlockPos getGroundPos(World world,int x,int z)
    {
        return new BlockPos(x,getGroundPosY(world,x,z) - 1,z);
    }
}
