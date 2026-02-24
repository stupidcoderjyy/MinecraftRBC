package com.jyy.rbc.RBC;


import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

public class PosHelper
{
    public static ChunkPos formerChunkPos;

    public static BlockPos getGroundPos(int x, int z, World world)
    {
        for (int i = 150;i > 50;--i)
        {
            BlockPos pos = new BlockPos(x,i,z);
            if (!(world.getBlockState(pos).getMaterial() == Material.AIR))
            {
                return new BlockPos(x, i + 1, z);
            }
        }
        return new BlockPos(x,80,z);
    }

    public static int getGroundPosY(int x, int z, World world)
    {
        for (int i = 150;i > 50;--i)
        {
            BlockPos pos = new BlockPos(x,i,z);
            if (!(world.getBlockState(pos).getMaterial() == Material.AIR))
                return i+1;
        }
        return 0;
    }
}
