package com.jyy.rbc.world;

import com.jyy.rbc.structure.structures.StructurePigFarm;
import com.jyy.rbc.structure.structures.StructureSmithPlus;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Random;

@Mod.EventBusSubscriber
public class StructureGenerator
{
    private static ChunkPos prePos = new ChunkPos(0,0);
    private static World world;
    private static BlockPos startPos;

    @SubscribeEvent
    public static void gen(DecorateBiomeEvent event)
    {
        world = event.getWorld();
        ChunkPos pos = event.getChunkPos();
        Random random  = world.rand;
        random.setSeed(world.getSeed() * pos.x * pos.z);
        int chance = random.nextInt(200);
        if (prePos == pos)
        {
            return;
        }
        else
        {
            prePos = pos;
        }
        switch (chance)
        {
            default:
                break;
            case 1:
                startPos = PosHelper.getGroundPos(world,pos.getXStart() + random.nextInt(15),pos.getZStart() + random.nextInt(15));
                if (is(Biomes.PLAINS) && is(Biomes.FOREST) && is(Biomes.DESERT)) return;
                new StructureSmithPlus(random).generate(world,startPos,random);
                break;
            case 2:
                startPos = PosHelper.getGroundPos(world,pos.getXStart() + random.nextInt(15),pos.getZStart() + random.nextInt(15));                if (is(Biomes.PLAINS) && is(Biomes.FOREST) && is(Biomes.DESERT)) return;
                if (is(Biomes.PLAINS) && is(Biomes.FOREST) && is(Biomes.DESERT)) return;
                new StructurePigFarm(random).generate(world,startPos,random);
                break;

        }
    }

    private static boolean is(Biome biome)
    {
        return !world.getBiome(startPos).equals(biome);
    }


}
