package com.jyy.rbc.structure.structures;

import com.jyy.rbc.structure.IStructure;
import com.jyy.rbc.structure.MS;
import com.jyy.rbc.structure.Structure;
import com.jyy.rbc.structure.loot.EnumLootType;
import com.jyy.rbc.structure.loot.table.TablePigFarm;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StructurePigFarm extends Structure implements IStructure
{

    public StructurePigFarm(Random random)
    {
        super("pig_farm", EnumLootType.WOODEN_STORAGE_BOX,new TablePigFarm(random));
    }

    @Override
    public void init(Random random, World world)
    {
        super.init(random, world);
        addCube(6,1,5,6,3,5, MS.OAK);
        addCube(6,1,1,6,3,1,MS.OAK);
        addCube(10,1,5,10,3,5,MS.OAK);
        addCube(10,1,1,10,3,1,MS.OAK);
        addCube(14,1,5,14,3,5,MS.OAK);
        addCube(14,1,1,14,3,1,MS.OAK);
        addCube(16,1,3,16,3,3,MS.OAK);
        addCube(6,3,2,6,3,4,MS.OAK.setMeta(8));
        addCube(15,4,4,16,4,2,MS.OAK_PLANK);
        addCube(13,4,2,11,4,4,MS.OAK_PLANK);
        addCube(8,4,4,9,4,2,MS.OAK_PLANK);
        addCube(7,1,5,9,3,5,MS.HARDENED_CLAY);
        addCube(11,1,5,13,3,5,MS.HARDENED_CLAY);
        addCube(7,1,1,9,3,1,MS.HARDENED_CLAY);
        addCube(11,1,1,13,3,1,MS.HARDENED_CLAY);
        addCube(15,1,1,16,3,1,MS.HARDENED_CLAY);
        addCube(16,1,5,16,3,5,MS.OAK);
        add(15,3,5,MS.OAK.setMeta(4));
        addCube(17,3,2,17,3,4,MS.HARDENED_CLAY);
        addCube(17,1,2,17,1,4,MS.HARDENED_CLAY);
        add(17,2,3,MS.HARDENED_CLAY);
        add(17,2,2,MS.GLASS_PANE);
        add(17,2,4,MS.GLASS_PANE);
        addCube(15,1,3,15,4,3,MS.LADDER.setMeta(4));
        addCube(17,3,0,6,3,0,MS.OAK_STAIRS.setMeta(2));
        addCube(16,4,1,7,4,1,MS.OAK_STAIRS.setMeta(2));
        addCube(7,4,4,7,4,2,MS.OAK.setMeta(8));
        addCube(10,4,2,10,4,4,MS.OAK.setMeta(8));
        addCube(14,4,2,14,4,4,MS.OAK.setMeta(8));
        addCube(16,5,2,14,5,2,MS.OAK_FENCE);
        addCube(16,5,4,14,5,4,MS.OAK_FENCE);
        add(16,5,3,MS.OAK_FENCE);
        addCube(6,4,1,6,4,5,MS.OAK_STAIRS);
        addCube(7,4,5,17,4,5,MS.OAK_STAIRS.setMeta(3));
        addCube(6,3,6,18,3,6,MS.OAK_STAIRS.setMeta(3));
        addCube(18,3,5,18,3,0,MS.OAK_STAIRS.setMeta(1));
        addCube(17,4,1,17,4,4,MS.OAK_STAIRS.setMeta(1));
        addCube(17,1,1,17,3,1,MS.COBBLESTONE);
        addCube(17,1,5,17,3,5,MS.COBBLESTONE);
        add(10,3,2,MS.TORCH.setMeta(3));
        add(14,3,2,MS.TORCH.setMeta(3));

        int hayBlockStartX = 9 + random.nextInt(3);
        addCube(hayBlockStartX,1,2,hayBlockStartX + 2,1,2,MS.HAY_BLOCK);
        add(hayBlockStartX + 1 ,2,2,MS.HAY_BLOCK.setMeta(8));

        int hay_2 = 7 + random.nextInt(4);
        add(hay_2,1,4,MS.HAY_BLOCK);
        if (random.nextBoolean()) add(hay_2 + 1,1,4,MS.HAY_BLOCK);

        addCube(6,1,0,6,1,-1,MS.OAK_FENCE);
        addCube(6,1,6,6,1,7,MS.OAK_FENCE);
        addCube(6,1,-2,4,1,-2,MS.OAK_FENCE);
        add(3,1,-2,MS.OAK_FENCE_GATE.setMeta(2));
        addCube(2,1,-2,2,1,8,MS.OAK_FENCE);
        addCube(3,1,8,6,1,8,MS.OAK_FENCE);
        add(4,1,7,MS.HAY_BLOCK);
        add(5,1,7,MS.HAY_BLOCK);
        add(5,1,6,MS.HAY_BLOCK);
        add(5,2,7,MS.HAY_BLOCK);

        int box_x = 7 + random.nextInt(6);
        int box_z = 2 + random.nextInt(3);
        add(box_x,5,box_z,MS.WOODEN_STORAGE);

        addEntity(4,2,3,new EntityPig(world));
        addEntity(4,2,6,new EntityPig(world));
        addEntity(4,2,8,new EntityPig(world));
        add(12,2,1,MS.GLASS_PANE);
        add(8,2,1,MS.GLASS_PANE);
        add(8,2,5,MS.GLASS_PANE);
        add(12,2,5,MS.GLASS_PANE);
        add(15,1,5,MS.OAK_DOOR.setMeta(3));
        add(15,2,5,MS.OAK_DOOR.setMeta(8));
        addCube(16,0,6,14,0,8,MS.GRASS_PATH);
        addCube(2,0,-2,13,0,8,MS.GRASS_BLOCK);
        addCube(14,0,5,17,0,1,MS.GRASS_BLOCK);
        addCube(17,0,6,17,0,8,MS.GRASS_BLOCK);



        //The following code isn't necessary in other structure classes
        List<Integer> Z2 = new ArrayList<>();
        List<Integer> Y2 = new ArrayList<>();
        Z.forEach(z -> Z2.add(z + 3));
        Y.forEach(y -> Y2.add(y + 1));
        Z = Z2;
        Y = Y2;


    }
}
