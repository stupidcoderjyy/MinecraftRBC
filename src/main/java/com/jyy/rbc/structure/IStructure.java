package com.jyy.rbc.structure;

import com.jyy.rbc.structure.loot.EnumLootType;
import com.jyy.rbc.structure.loot.table.LootTable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;


public interface IStructure
{
    void add(int x, int y, int z, MBS mbs);

    void init(Random random,World world);

    void clear();

    void generate(World world, BlockPos startPos,Random random);

    void generateEntities(World world,BlockPos startPos);

    void addEntity(int x, int y, int z, Entity entity);

    void loot(TileEntity tileEntity, EnumLootType type, LootTable table);

    void setBaseRegion(int sx, int sz, int ex, int ez, int y, IBlockState state);
}
