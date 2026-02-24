package com.jyy.rbc.Block;

import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Main;
import com.jyy.rbc.Util.IHasModel;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;

public class BlockBase extends Block implements IHasModel
{
    public BlockBase(String name, Material material, CreativeTabs tab, SoundType sound, float hardness, float resistance, String toolClass, int level, float light)
    {
        super(material);
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(tab);
        setSoundType(sound);
        setHardness(hardness);
        setResistance(resistance);
        setHarvestLevel(toolClass, level);
        setLightLevel(light);

        ModBlocks.BLOCKS.add(this);
        ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
    }

    public BlockBase(String name,Material material,SoundType soundType,float hardness,float resistance)
    {
        super(material);
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(Main.RBC);
        setSoundType(soundType);
        setHardness(hardness);
        setResistance(resistance);
    }


    @Override
    public void registerModels()
    {
        Main.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }
}

