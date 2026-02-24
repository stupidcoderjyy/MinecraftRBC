package com.jyy.rbc.structure.structures;

import com.jyy.rbc.structure.IStructure;
import com.jyy.rbc.structure.MS;
import com.jyy.rbc.structure.Structure;
import com.jyy.rbc.structure.loot.EnumLootType;
import net.minecraft.world.World;

import java.util.Random;

public class StructureAnvilTrap extends Structure implements IStructure
{
    public StructureAnvilTrap()
    {
        super("anvil_trap",EnumLootType.NULL, null);
    }

    @Override
    public void init(Random random, World world)
    {
        super.init(random, world);
        addCube(1,-1,1,-1,-1,-1, MS.OBSIDIAN);
        addCube(-1,0,-1,1,1,-1,MS.IRON_BARS);
        addCube(-1,0,1,1,1,1,MS.IRON_BARS);
        addCube(-1,1,0,-1,0,0,MS.IRON_BARS);
        addCube(1,1,0,1,0,0,MS.IRON_BARS);
        addCube(0,25,0,0,26,0,MS.ANVIL);
    }
}
