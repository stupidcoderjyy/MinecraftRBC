package com.jyy.rbc.structure.structures;


import com.jyy.rbc.structure.IStructure;
import com.jyy.rbc.structure.MS;
import com.jyy.rbc.structure.Structure;
import com.jyy.rbc.structure.loot.EnumLootType;
import com.jyy.rbc.structure.loot.table.TableSmith;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

import java.util.Random;

public class StructureSmithPlus extends Structure implements IStructure
{
    public StructureSmithPlus(Random random)
    {
        super("smith_plus",EnumLootType.WOODEN_STORAGE_BOX,new TableSmith(random));
    }

    @Override
    public void init(Random random, World world)
    {
        super.init(random, world);
        addCube(1,1,2,10,1,8, MS.COBBLESTONE);
        addCube(1,5,2,6,5,8,MS.COBBLESTONE);
        addCube(1,6,2,1,6,8,MS.STONE_SLAB_BOTTOM);
        addCube(1,2,2,3,2,4,MS.COBBLESTONE);
        add(2,2,3,MS.LAVA);
        add(3,2,3,MS.LAVA);
        addCube(1,4,2,3,4,4,MS.COBBLESTONE);
        addCube(6,4,4,6,2,3,MS.IRON_BARS);
        addCube(1,3,3,1,3,4,MS.IRON_BARS);
        addCube(4,4,2,4,2,5,MS.COBBLESTONE);
        addCube(5,2,5,5,4,5,MS.COBBLESTONE);
        addCube(1,2,8,1,4,8,MS.OAK_FENCE);
        addCube(7,1,8,7,5,8,MS.OAK);
        addCube(10,1,8,10,5,8,MS.OAK);
        addCube(10,1,2,10,5,2,MS.OAK);
        addCube(10,2,3,10,5,7,MS.OAK_PLANK);
        addCube(7,1,2,7,5,2,MS.OAK);
        addCube(6,6,1,6,6,9,MS.OAK_STAIRS);
        addCube(7,7,1,7,7,9,MS.OAK_STAIRS);
        addCube(8,8,1,8,8,9,MS.OAK_STAIRS);
        addCube(9,8,1,9,8,9,MS.OAK_STAIRS.setMeta(1));
        addCube(10,7,9,10,7,1,MS.OAK_STAIRS.setMeta(1));
        addCube(11,6,9,11,6,1,MS.OAK_STAIRS.setMeta(1));
        add(9,7,1,MS.OAK_STAIRS.setMeta(4));
        add(8,7,1,MS.OAK_STAIRS.setMeta(5));
        addCube(4,3,5,4,4,5,MS.FURNACE.setMeta(3));
        addCube(5,2,4,5,3,3,MS.WOODEN_STORAGE);
        addCube(9,5,3,9,5,7,MS.WOODEN_SLAB.setMeta(8));
        addCube(7,5,7,7,5,3,MS.WOODEN_SLAB.setMeta(8));
        addCube(2,6,2,5,6,2,MS.STONE_SLAB_BOTTOM);
        addCube(5,6,8,2,6,8,MS.STONE_SLAB_BOTTOM);
        addCube(1,3,2,3,3,2,MS.COBBLESTONE);
        addCube(5,4,2,6,2,2,MS.COBBLESTONE);
        addCube(9,7,2,8,2,2,MS.OAK_PLANK);
        addCube(8,7,8,9,2,8,MS.OAK_PLANK);
        addCube(6,2,5,6,4,5,MS.OAK);
        add(7,6,5,MS.WOODEN_STORAGE);
        add(9,6,3,MS.WOODEN_STORAGE);
        add(8,4,7,MS.TORCH.setMeta(1));
        add(10,6,2,MS.OAK_PLANK);
        add(7,6,2,MS.OAK_PLANK);
        add(10,6,1,MS.OAK_STAIRS.setMeta(4));
        add(10,6,9,MS.OAK_STAIRS.setMeta(4));
        add(7,6,9,MS.OAK_STAIRS.setMeta(5));
        add(7,6,1,MS.OAK_STAIRS.setMeta(5));
        add(7,6,8,MS.OAK_PLANK);
        add(10,6,8,MS.OAK_PLANK);
        addCube(7,4,7,7,2,6,MS.OAK_PLANK);
        add(7,2,5,MS.ANVIL);
        add(7,2,7,MS.OAK_DOOR);
        add(7,3,7,MS.OAK_DOOR.setMeta(8));
        add(10,3,5,MS.GLASS_PANE);
        addCube(8,3,8,9,3,8,MS.GLASS_PANE);
        addCube(8,3,2,9,3,2,MS.GLASS_PANE);
        add(9,2,3,MS.CRAFTING_BENCH);
        addCube(0,1,5,0,1,7,MS.STONE_STAIRS);
        addCube(2,1,9,5,1,9,MS.STONE_STAIRS.setMeta(3));
        add(8,7,9,MS.OAK_STAIRS.setMeta(5));
        add(9,7,9,MS.OAK_STAIRS.setMeta(4));

        setBaseRegion(1,2,11,9,0, Blocks.AIR.getDefaultState());
    }
}
