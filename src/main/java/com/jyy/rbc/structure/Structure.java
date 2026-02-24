package com.jyy.rbc.structure;

import com.jyy.rbc.TileEntity.TEStorageBoxWood;
import com.jyy.rbc.structure.loot.EnumLootType;
import com.jyy.rbc.structure.loot.Loot;
import com.jyy.rbc.structure.loot.table.LootTable;
import com.jyy.rbc.structure.thread.ThreadStructureGen;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class Structure implements IStructure
{
    public List<Integer> X = new ArrayList<>();
    public List<Integer> Y = new ArrayList<>();
    public List<Integer> Z = new ArrayList<>();
    public List<BlockPos> ENTITY_POS = new ArrayList<>();
    public List<Entity> ENTITIES = new ArrayList<>();
    public List<MBS> MBS = new ArrayList<>();
    public String name;
    public Random random;
    public EnumLootType type;
    public LootTable table;

    public BaseRegion region;

    public Structure(String name,EnumLootType type,LootTable table)
    {
        this.name = name;
        this.type = type;
        this.table = table;
        region = null;
    }

    @Override
    public void add(int x, int y, int z, MBS mbs)
    {
        this.X.add(x);
        this.Y.add(y);
        this.Z.add(z);
        this.MBS.add(mbs);
    }

    @Override
    public void init(Random random, World world)
    {
        this.random = random;
    }

    @Override
    public void clear()
    {
        this.X.clear();
        this.Y.clear();
        this.Z.clear();
        this.MBS.clear();
    }

    @Override
    public void generate(World world, BlockPos startPos,Random random)
    {
        init(random,world );
        int size = X.size();
        for (int i = 0; i < size ; i++)
        {
            int x = startPos.getX() + X.get(i);
            int y = startPos.getY() + Y.get(i);
            int z = startPos.getZ() + Z.get(i);
            BlockPos pos = new BlockPos(x,y,z);
            MBS mbs = MBS.get(i);
            IBlockState state = mbs.getBlock().getStateFromMeta(mbs.getStateMeta());
            Objects.requireNonNull(world.getMinecraftServer()).addScheduledTask(()->
            {
                world.setBlockState(pos,state);
                if (mbs.loot)
                {
                    TileEntity te = world.getTileEntity(pos);
                    assert te != null;
                    loot(te,type,table);
                }
            });
        }
        if (region != null)
        {
            region.setStartPos(startPos).setMaterial(world.getBlockState(startPos)).generateBase(world);
        }
        Objects.requireNonNull(world.getMinecraftServer()).addScheduledTask(()-> generateEntities(world,startPos));
        clear();
    }

    @Override
    public void generateEntities(World world, BlockPos startPos)
    {
        int size = ENTITIES.size();
        for (int i = 0 ; i < size ; i ++)
        {
            BlockPos pos = ENTITY_POS.get(i);
            int x = startPos.getX() + pos.getX();
            int y = startPos.getY() + pos.getY();
            int z = startPos.getZ() + pos.getZ();
            Entity entity = ENTITIES.get(i);
            entity.setPositionAndUpdate(x,y,z);
            world.spawnEntity(entity);
            entity.onAddedToWorld();
            entity.onUpdate();
            entity.onEntityUpdate();
        }
    }

    @Override
    public void addEntity(int x, int y, int z, Entity entity)
    {
        ENTITY_POS.add(new BlockPos(x,y,z));
        ENTITIES.add(entity);
    }

    @Override
    public void loot(TileEntity tileEntity, EnumLootType type, LootTable table)
    {
        table.initLootTable();
        switch (type)
        {
            case NULL:
                break;
            case WOODEN_STORAGE_BOX:
                TEStorageBoxWood te = (TEStorageBoxWood)tileEntity;
                int size = te.contents.getSlots();

                for (int i = 0 ; i < size ; i ++)
                {
                    long seed = (long) tileEntity.getPos().getX() * tileEntity.getPos().getY() * (i + 1);
                    Loot loot = table.simpleLoot(seed);

                    ItemStack stack = new ItemStack(loot.getItem(), loot.getFinalCount());
                    if (!te.contents.getStackInSlot(i).equals(ItemStack.EMPTY)) continue;
                    te.contents.setStackInSlot(i,stack);
                }
        }
        table.clear();
    }

    @Override
    public void setBaseRegion(int sx, int sz, int ex, int ez, int y, IBlockState state)
    {
        region = new BaseRegion(sx,sz,ex,ez,y,state);
    }


    public void addCube(int x0,int y0,int z0,int x1,int y1,int z1,MBS mbs)
    {
        int sx = Math.min(x0,x1),ex = Math.max(x0,x1);
        int sy = Math.min(y0,y1),ey = Math.max(y0,y1);
        int sz = Math.min(z0,z1),ez = Math.max(z0,z1);
        for (int x = sx ; x <= ex ; x++)
        {
            for (int y = sy ; y <= ey ; y ++)
            {
                for (int z = sz ; z <= ez ; z ++)
                {
                    this.add(x,y,z,mbs);
                }
            }
        }
    }


}
