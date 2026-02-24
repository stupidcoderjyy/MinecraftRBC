package com.jyy.rbc.card;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;

public interface IBasicSkillCard
{
    @SideOnly(Side.CLIENT)
    void executeBSC(int level, World world, EntityPlayerSP playerSP);

    void executeBSS(int level, World world, EntityPlayerMP playerMP);

    @SideOnly(Side.CLIENT)
    void renderText(ItemStack stack, List<String> toolTip);

    @SideOnly(Side.CLIENT)
    void clearEffectsC(World world,EntityPlayerSP playerSP);

    void clearEffectsS(World world,EntityPlayerMP playerMP);
}
