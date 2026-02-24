package com.jyy.rbc.Init;

import com.jyy.rbc.Block.*;
import com.jyy.rbc.Main;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import java.util.ArrayList;
import java.util.List;

public class ModBlocks
{
    public static final List<Block> BLOCKS = new ArrayList<>();
    public static final Block WOODEN_STORAGE_BOX = new BlockStorageBox(Material.WOOD,SoundType.WOOD, EnumStorageBoxType.WOOD,"axe",1,2.0F,5.0F);
    public static final Block IRON_STORAGE_BOX = new BlockStorageBox(Material.IRON,SoundType.METAL,EnumStorageBoxType.IRON,"pickaxe",1,5.0F,10.0F);
    public static final Block GOLD_STORAGE_BOX = new BlockStorageBox(Material.IRON,SoundType.METAL,EnumStorageBoxType.GOLD,"pickaxe",2,3.0F,5.0F);
    public static final Block DIAMOND_STORAGE_BOX = new BlockStorageBox(Material.IRON,SoundType.METAL,EnumStorageBoxType.DIAMOND,"pickaxe",2,10.0F,20.0F);
    public static final Block ULTIMATE_STORAGE_BOX = new BlockStorageBox(Material.IRON,SoundType.METAL,EnumStorageBoxType.ULTIMATE,"pickaxe",3,-1.0F,100.0F);
    public static final Block MANA_MANAGER = new BlockManaManager("mana_manager",Material.IRON,Main.RBC,SoundType.METAL,10.0F,10.0F,"pickaxe",2,0.0F);

}
