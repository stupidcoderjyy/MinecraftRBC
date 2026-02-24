package com.jyy.rbc.structure.structures;

import com.jyy.rbc.structure.IStructure;
import com.jyy.rbc.structure.MS;
import com.jyy.rbc.structure.Structure;
import com.jyy.rbc.structure.loot.EnumLootType;
import net.minecraft.world.World;

import java.util.Random;

public class StructureTNTTrap extends Structure implements IStructure
{
    public StructureTNTTrap()
    {
        super("tnt_trap",EnumLootType.NULL, null);
    }

    @Override
    public void init(Random random, World world)
    {
        super.init(random, world);
        addCube(-1,-1,1,1,25,-1,MS.AIR);
        addCube(1,-1,1,-1,-1,-1, MS.OBSIDIAN);
        addCube(-1,0,-1,1,1,-1,MS.IRON_BARS);
        addCube(-1,0,1,1,1,1,MS.IRON_BARS);
        addCube(-1,1,0,-1,0,0,MS.IRON_BARS);
        addCube(1,1,0,1,0,0,MS.IRON_BARS);

        addCube(-1,24,-1,1,24,1,MS.REDSTONE_BLOCK);
        add(-1,23,-1,MS.TNT);
        add(1,23,-1,MS.TNT);
        add(1,23,1,MS.TNT);
        add(-1,23,1,MS.TNT);
        addCube(-1,25,-1,1,25,1,MS.TNT);

    }
}
