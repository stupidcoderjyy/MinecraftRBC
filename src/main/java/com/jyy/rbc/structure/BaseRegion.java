package com.jyy.rbc.structure;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.xml.dtd.impl.Base;

public class BaseRegion
{
    public int startX;
    public int startZ;
    public int endX;
    public int endZ;
    public int levelY;

    public BaseRegion setMaterial(IBlockState material)
    {
        this.material = material;
        return this;
    }

    public IBlockState material;

    public BaseRegion setStartPos(BlockPos startPos)
    {
        this.startPos = startPos;
        return this;
    }

    public BlockPos startPos;

    public BaseRegion(int startX, int startZ, int endX, int endZ, int levelY, IBlockState material)
    {
        this.startX = Math.min(startX,endX);
        this.startZ = Math.min(startZ,endZ);
        this.endX = Math.max(startX,endX);
        this.endZ = Math.max(startZ,endZ);
        this.levelY = levelY;
        this.material = material;
    }

    public void generateBase(World world)
    {
        for (int x = startX; x <= endX ; x++)
        {
            for (int z = startZ ; z <= endZ ; z++)
            {
                for (int y = startPos.getY() + levelY ; y >= 0 ; --y)
                {
                    BlockPos pos = new BlockPos(x + startPos.getX(),y,z + startPos.getZ());
                    if (world.getBlockState(pos).getBlock().equals(Blocks.AIR) || world.getBlockState(pos).getBlock().equals(Blocks.TALLGRASS))
                    {
                        world.setBlockState(pos,material);
                    }
                    else
                    {
                        break;
                    }


                }
            }
        }
    }
}
