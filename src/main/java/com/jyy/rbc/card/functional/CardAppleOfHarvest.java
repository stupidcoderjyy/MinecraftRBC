package com.jyy.rbc.card.functional;

import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.RBCBlocks;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.message.RBCOtherInstantEffectS;
import com.jyy.rbc.NetWork.message.RBCSelfInstantEffectS;
import com.jyy.rbc.RBC.ChallengeBlock;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.EnumCardRarity;
import com.jyy.rbc.card.ICardExecutable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.util.Random;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;


public class CardAppleOfHarvest extends CardBase implements ICardExecutable
{
    private final List<IBlockState> BLOCK_STATES= new ArrayList<>();


    public CardAppleOfHarvest(int id)
    {
        super("apple_of_harvest", 4, 0.5F, 0, 85, false, EnumCardRarity.LEGENDARY,0, id);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {
        sendPacketToServer(new RBCSelfInstantEffectS(getId()),world);
        if (world.playerEntities.size() != 1)  sendPacketToServer(new RBCOtherInstantEffectS(getId()),world);
    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException
    {
        FileInputStream stream = new FileInputStream(Main.RBC_CONFIG_FILE);
        Properties properties = new Properties();
        properties.load(stream);
        Enumeration<?>  enumeration = properties.propertyNames();
        while (enumeration.hasMoreElements())
        {
            String name = (String) enumeration.nextElement();
            int meta = Integer.parseInt(properties.getProperty(name));
            Block block = Block.getBlockFromName(name);
            try
            {
                BLOCK_STATES.add(block.getStateFromMeta(meta));
            }
            catch (NullPointerException e)
            {
                throw new NullPointerException(name + ":null");
            }
        }

        int size = BLOCK_STATES.size();
        BlockPos pos = playerMP.getPosition();
        int y = pos.getY() - 1;
        int x0 = pos.getX() - 2,x1 = pos.getX() + 2;
        int z0 = pos.getZ() - 2,z1 = pos.getZ() + 2;
        for (int x = x0; x <= x1 ; x++)
        {
            for (int z = z0 ; z <= z1 ; z++)
            {
                int i = new Random().nextInt(size - 1);
                world.setBlockState(new BlockPos(x,y,z),BLOCK_STATES.get(i));
            }
        }
    }
}
