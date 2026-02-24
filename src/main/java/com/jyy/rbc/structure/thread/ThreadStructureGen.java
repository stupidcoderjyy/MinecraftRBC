package com.jyy.rbc.structure.thread;

import com.jyy.rbc.structure.MBS;
import com.jyy.rbc.structure.Structure;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Objects;
import java.util.Random;

public class ThreadStructureGen extends Thread
{
    private final Structure structure;
    private final World world;
    private final Random random;
    private final BlockPos startPos;


    public ThreadStructureGen(Structure structure, World world, Random random, BlockPos startPos)
    {
        this.structure = structure;
        this.world = world;
        this.random = random;
        this.startPos = startPos;
    }

    @Override
    public void run()
    {
        super.run();
        structure.init(random,world );
        int size = structure.X.size();
        for (int i = 0; i < size ; i++)
        {
            int x = startPos.getX() + structure.X.get(i);
            int y = startPos.getY() + structure.Y.get(i);
            int z = startPos.getZ() + structure.Z.get(i);
            BlockPos pos = new BlockPos(x,y,z);
            MBS mbs = structure.MBS.get(i);
            IBlockState state = mbs.getBlock().getStateFromMeta(mbs.getStateMeta());
            Objects.requireNonNull(world.getMinecraftServer()).addScheduledTask(()->
            {
                world.setBlockState(pos,state);
                if (mbs.loot)
                {
                    TileEntity te = world.getTileEntity(pos);
                    assert te != null;
                    structure.loot(te,structure.type,structure.table);
                }
            });
        }
        Objects.requireNonNull(world.getMinecraftServer()).addScheduledTask(()-> structure.generateEntities(world,startPos));
        structure.clear();
    }
}
