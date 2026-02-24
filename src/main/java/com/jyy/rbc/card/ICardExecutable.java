package com.jyy.rbc.card;


import com.jyy.rbc.Capability.RBCData;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;


public interface ICardExecutable
{
    @SideOnly(Side.CLIENT)
    void executeC(World world, EntityPlayerSP playerSP, RBCData data);

    @SideOnly(Side.CLIENT)
    void executeRebornC(World world, EntityPlayerSP playerSP, RBCData data);

    void executeS(World world, EntityPlayerMP playerMP) throws IOException;

    void executeRebornS(World world, EntityPlayerMP playerMP);
    @SideOnly(Side.CLIENT)
    void renderText(ItemStack stack, List<String> toolTip);

    CardBase getInstance() throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException;
}
