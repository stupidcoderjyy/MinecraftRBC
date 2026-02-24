package com.jyy.rbc.Init;

import com.jyy.rbc.Main;
import com.jyy.rbc.RBC.ChallengeBlock;
import jdk.nashorn.internal.ir.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class RBCBlocks
{
    public static final List<ChallengeBlock> GAME_BLOCK_LIST = new ArrayList<>();
    public static final List<Integer> RBC_COLOR_LIST = new ArrayList<>(16);

    //difficulty = 0
    public static ChallengeBlock grass,dirt,oak,birch,stone,gravel,sand,oak_leaves,birch_leaves,andesite,clay,granite,diorite,water,oak_planks,birch_planks,chest,crafting_table,furnace;
    //difficulty = 1
    public static ChallengeBlock grass_path,stone_slab,cobblestone_slab,bedrock,polished_granite,polished_diorite,polished_andesite,oak_fence,birch_fence;
    //difficulty = 2
    public static ChallengeBlock coal_ore,glass,glass_pane,brick,flower_pot,torch_1,stone_bricks_0,stone_bricks_2,stone_bricks_3;
    //difficulty = 3
    public static ChallengeBlock iron_ore,sandstone_a_1,sandstone_a_2,sandstone_slab_a,sandstone_stair_a;
    //d = 4
    public static ChallengeBlock redstone_ore,gold_ore,iron_block,cactus,iron_bars,hopper,torch_2,obsidian;

    //d = 5
    public static ChallengeBlock bookshelf,hay_block,wool,dropper,trapped_chest,pressure_plate_c,pressure_plate_d,stained_glass;
    //d = 6
    public static ChallengeBlock diamond_ore,lapis_ore,redstone_block,gold_block,jukebox,dispenser,tnt,concrete,rail,cauldron;

    //d = 7
    public static ChallengeBlock netherrack,soul_sand,nether_brick,waterlily,redstone_lamp,glowstone,quartz_ore,quartz_block,mossy_cobblestone;
    //d = 8
    public static ChallengeBlock enchanting_table,ender_chest,anvil_0,anvil_1,repeater,comparator,observer,detector_rail,activator_rail,nether_brick_fence;

    //d = 9
    public static ChallengeBlock anvil_2,daylight_detector,red_nether_brick,wart_block;

    //d = 10
    public static ChallengeBlock podzol,coarse_dirt,spruce_wood,spruce_leaves,stone_bricks_1;

    //d = 11
    public static ChallengeBlock diamond_block,lapis_block,emerald_block,jungle_wood,jungle_leaves,jungle_sapling,jungle_wood_planks,acacia_wood,acacia_planks,acacia_leaves,terracotta_1,terracotta_2,terracotta_3,terracotta_4,terracotta_5,terracotta_6,terracotta_7,terracotta_8,terracotta_9,terracotta_10,terracotta_11,terracotta_12,terracotta_13,terracotta_14,terracotta_15,terracotta_16;

    public static ChallengeBlock ice,snow,pumpkin,pumpkin_lamp,web,end_portal,end_stone,end_stone_brick,dragon_skull;



    @SideOnly(Side.CLIENT)
    public static void init() throws IOException {
        initColor();
        grass = new ChallengeBlock(Blocks.GRASS,3);
        dirt  = new ChallengeBlock(Blocks.DIRT,3);
        oak = new ChallengeBlock(Blocks.LOG, I18n.format("rbc.oak_wood"),new ItemStack(Blocks.LOG,1,0),new int[]{0,8,4},3);
        birch = new ChallengeBlock(Blocks.LOG,I18n.format("rbc.birch_wood"),new ItemStack(Blocks.LOG,1,2),new int[]{2,6,10},3);
        stone = new ChallengeBlock(Blocks.STONE.getStateFromMeta(0),Blocks.STONE.getLocalizedName(),new ItemStack(Blocks.STONE),3);
        gravel = new ChallengeBlock(Blocks.GRAVEL,3);
        sand = new ChallengeBlock(Blocks.SAND,3);
        oak_leaves = new ChallengeBlock(Blocks.LEAVES,I18n.format("rbc.oak_leaves"),new ItemStack(Blocks.LEAVES,1,0),new int[]{0,8,4},3);
        andesite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(5),I18n.format("rbc.andesite"),new ItemStack(Blocks.STONE,1,5),3);
        birch_leaves = new ChallengeBlock(Blocks.LEAVES,I18n.format("rbc.birch_leaves"),0,new int[]{2,6,10},3);
        clay = new ChallengeBlock(Blocks.CLAY,3);
        granite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(1),I18n.format("rbc.granite"),new ItemStack(Blocks.STONE,1,1),3);
        diorite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(3),I18n.format("rbc.diorite"),new ItemStack(Blocks.STONE,1,3),3);
        water = new ChallengeBlock(Blocks.WATER,new ItemStack(Items.WATER_BUCKET),3);
        oak_planks = new ChallengeBlock(Blocks.PLANKS.getStateFromMeta(0),I18n.format("rbc.oak_planks"),new ItemStack(Blocks.PLANKS,1,0),3);
        birch_planks = new ChallengeBlock(Blocks.PLANKS.getStateFromMeta(2),I18n.format("rbc.birch_planks"),new ItemStack(Blocks.PLANKS,1,2),3);
        chest = new ChallengeBlock(Blocks.CHEST,new int[]{2,3,4,5},3);
        crafting_table = new ChallengeBlock(Blocks.CRAFTING_TABLE,3);
        furnace = new ChallengeBlock(Blocks.FURNACE,new int[]{2,3,4,5},3);
        grass_path = new ChallengeBlock(Blocks.GRASS_PATH,0);
        stone_slab = new ChallengeBlock(Blocks.STONE_SLAB,I18n.format("rbc.stone_slab"),new ItemStack(Blocks.STONE_SLAB,1,0),new int[]{0,8},0);
        cobblestone_slab = new ChallengeBlock(Blocks.STONE_SLAB,I18n.format("rbc.cobblestone_slab"),new ItemStack(Blocks.STONE_SLAB,1,3),new int[]{3,11},0);
        bedrock = new ChallengeBlock(Blocks.BEDROCK,0);
        polished_andesite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(6),I18n.format("rbc.polished_andesite"),new ItemStack(Blocks.STONE,1,6),0);
        polished_diorite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(4),I18n.format("rbc.polished_diorite"),new ItemStack(Blocks.STONE,1,4),0);
        polished_granite = new ChallengeBlock(Blocks.STONE.getStateFromMeta(2),I18n.format("rbc.polished_granite"),new ItemStack(Blocks.STONE,1,2),0);
        oak_fence = new ChallengeBlock(Blocks.OAK_FENCE,0);
        birch_fence = new ChallengeBlock(Blocks.BIRCH_FENCE,0);
        coal_ore = new ChallengeBlock(Blocks.COAL_ORE,0);
        glass = new ChallengeBlock(Blocks.GLASS,0);
        glass_pane = new ChallengeBlock(Blocks.GLASS_PANE,0);
        brick = new ChallengeBlock(Blocks.BRICK_BLOCK,0);
        flower_pot = new ChallengeBlock(Blocks.FLOWER_POT,Blocks.FLOWER_POT.getLocalizedName(),new ItemStack(Items.FLOWER_POT),new int[]{0},0);
        torch_1 = new ChallengeBlock(Blocks.TORCH,new int[]{1,2,3,4,5},0);
        stone_bricks_0 = new ChallengeBlock(Blocks.STONEBRICK.getDefaultState(),I18n.format("rbc.stone_bricks_0"),new ItemStack(Blocks.STONEBRICK,1,0),0);
        stone_bricks_2 = new ChallengeBlock(Blocks.STONEBRICK.getStateFromMeta(2),I18n.format("rbc.stone_bricks_2"),new ItemStack(Blocks.STONEBRICK,1,2),0);
        stone_bricks_3 = new ChallengeBlock(Blocks.STONEBRICK.getStateFromMeta(3),I18n.format("rbc.stone_bricks_3"),new ItemStack(Blocks.STONEBRICK,1,3),0);
        iron_ore = new ChallengeBlock(Blocks.IRON_ORE,0);
        sandstone_a_1 = new ChallengeBlock(Blocks.SANDSTONE.getStateFromMeta(1),I18n.format("rbc.sandstone_a_1"),new ItemStack(Blocks.SANDSTONE,1,1),0);
        sandstone_a_2 = new ChallengeBlock(Blocks.SANDSTONE.getStateFromMeta(2),I18n.format("rbc.sandstone_a_2"),new ItemStack(Blocks.SANDSTONE,1,2),0);
        sandstone_slab_a = new ChallengeBlock(Blocks.STONE_SLAB,I18n.format("rbc.sandstone_slab_a"),new ItemStack(Blocks.STONE_SLAB,1,1),new int[]{1,9},1);
        sandstone_stair_a = new ChallengeBlock(Blocks.SANDSTONE_STAIRS,I18n.format("rbc.sandstone_stair_a"),new ItemStack(Blocks.SANDSTONE_STAIRS,1,0),new int[]{0,1,2,3,4,5,6,7},1);
        redstone_ore = new ChallengeBlock(Blocks.LIT_REDSTONE_ORE.getDefaultState(),I18n.format("rbc.redstone_ore"),new ItemStack(Blocks.REDSTONE_ORE),5);
        gold_ore = new ChallengeBlock(Blocks.GOLD_ORE,3);
        iron_block = new ChallengeBlock(Blocks.IRON_BLOCK,0);
        cactus = new ChallengeBlock(Blocks.CACTUS,0);
        iron_bars = new ChallengeBlock(Blocks.IRON_BARS,0);
        hopper = new ChallengeBlock(Blocks.HOPPER,new int[]{0,2,3,4,5},4);
        torch_2 = new ChallengeBlock(Blocks.REDSTONE_TORCH,new int[]{1,2,3,4,5},4);
        obsidian = new ChallengeBlock(Blocks.OBSIDIAN,0);
        wool = new ChallengeBlock(Blocks.WOOL,"wool",RBC_COLOR_LIST,0);
        bookshelf = new ChallengeBlock(Blocks.BOOKSHELF,3);
        hay_block = new ChallengeBlock(Blocks.HAY_BLOCK,new int[]{0,4,8},5);
        dropper = new ChallengeBlock(Blocks.DROPPER,new int[]{0,1,2,3,4,5},5);
        trapped_chest = new ChallengeBlock(Blocks.TRAPPED_CHEST,new int[]{2,3,4,5},5);
        pressure_plate_c = new ChallengeBlock(Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE,2);
        pressure_plate_d = new ChallengeBlock(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE,5);
        stained_glass = new ChallengeBlock(Blocks.STAINED_GLASS,"stained_glass",RBC_COLOR_LIST,5);
        diamond_ore = new ChallengeBlock(Blocks.DIAMOND_ORE,6);
        lapis_ore = new ChallengeBlock(Blocks.LAPIS_ORE,6);
        redstone_block = new ChallengeBlock(Blocks.REDSTONE_BLOCK,0);
        gold_block = new ChallengeBlock(Blocks.GOLD_BLOCK,6);
        jukebox = new ChallengeBlock(Blocks.JUKEBOX,6);
        dispenser = new ChallengeBlock(Blocks.DISPENSER,new int[]{0,1,2,3,4,5},6);
        tnt = new ChallengeBlock(Blocks.TNT,6);
        concrete = new ChallengeBlock(Blocks.CONCRETE,"concrete",RBC_COLOR_LIST,5);
        rail = new ChallengeBlock(Blocks.RAIL,new int[]{0,1,2,3,4,5,6,7,8,9},0);
        cauldron = new ChallengeBlock(Blocks.CAULDRON,new ItemStack(Items.CAULDRON),3);
        netherrack = new ChallengeBlock(Blocks.NETHERRACK,1);
        soul_sand = new ChallengeBlock(Blocks.SOUL_SAND,1);
        nether_brick = new ChallengeBlock(Blocks.NETHER_BRICK,1);
        waterlily = new ChallengeBlock(Blocks.WATERLILY,4);
        redstone_lamp = new ChallengeBlock(Blocks.REDSTONE_LAMP,4);
        glowstone = new ChallengeBlock(Blocks.GLOWSTONE,2);
        quartz_ore = new ChallengeBlock(Blocks.QUARTZ_ORE,2);
        quartz_block = new ChallengeBlock(Blocks.QUARTZ_BLOCK,2);
        mossy_cobblestone = new ChallengeBlock(Blocks.MOSSY_COBBLESTONE,6);
        enchanting_table = new ChallengeBlock(Blocks.ENCHANTING_TABLE,7);
        ender_chest = new ChallengeBlock(Blocks.ENDER_CHEST,new int[]{2,3,4,5},8);
        anvil_0 = new ChallengeBlock(Blocks.ANVIL,I18n.format("rbc.anvil_0"),0,new int[]{0,1,2,3},6);
        anvil_1 = new ChallengeBlock(Blocks.ANVIL,I18n.format("rbc.anvil_1"),1,new int[]{4,5,6,7},6);
        repeater = new ChallengeBlock(Blocks.POWERED_REPEATER,new ItemStack(Items.REPEATER),new int[]{0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15},7);
        comparator = new ChallengeBlock(Blocks.UNPOWERED_COMPARATOR,new ItemStack(Items.COMPARATOR),new int[]{0,1,2,3},7);
        observer = new ChallengeBlock(Blocks.OBSERVER,new int[]{0,1,2,3,4,5},7);
        detector_rail = new ChallengeBlock(Blocks.DETECTOR_RAIL,new int[]{0,1,2,3,4,5,6,7,8,9},7);
        activator_rail = new ChallengeBlock(Blocks.ACTIVATOR_RAIL,new int[]{0,1,2,3,4,5,6,7,8,9},7);
        nether_brick_fence = new ChallengeBlock(Blocks.NETHER_BRICK_FENCE,8);
        anvil_2 = new ChallengeBlock(Blocks.ANVIL,I18n.format("rbc.anvil_2"),2,new int[]{8,9,10,11},6);
        daylight_detector = new ChallengeBlock(Blocks.DAYLIGHT_DETECTOR,6);
        red_nether_brick = new ChallengeBlock(Blocks.RED_NETHER_BRICK,8);
        wart_block = new ChallengeBlock(Blocks.NETHER_WART_BLOCK,8);
        podzol = new ChallengeBlock(Blocks.DIRT.getStateFromMeta(2),I18n.format("rbc.podzol"),new ItemStack(Blocks.DIRT,1,2),10);
        coarse_dirt = new ChallengeBlock(Blocks.DIRT.getStateFromMeta(1),I18n.format("rbc.coarse_dirt"),new ItemStack(Blocks.DIRT,1,1),10);
        spruce_leaves = new ChallengeBlock(Blocks.LEAVES,I18n.format("rbc.spruce_leaves"),new ItemStack(Blocks.LEAVES,1,1),new int[]{1,5,9},10);
        spruce_wood = new ChallengeBlock(Blocks.LOG, I18n.format("rbc.spruce_wood"),new ItemStack(Blocks.LOG,1,1),new int[]{1,5,9},10);
        stone_bricks_1 = new ChallengeBlock(Blocks.STONEBRICK.getStateFromMeta(1),I18n.format("rbc.stone_bricks_1"),new ItemStack(Blocks.STONEBRICK,1,1),10);
        diamond_block = new ChallengeBlock(Blocks.DIAMOND_BLOCK,9);
        lapis_block = new ChallengeBlock(Blocks.LAPIS_BLOCK,8);
        emerald_block = new ChallengeBlock(Blocks.EMERALD_BLOCK,9);
        jungle_wood = new ChallengeBlock(Blocks.LOG, I18n.format("rbc.jungle_wood"),new ItemStack(Blocks.LOG,1,3),new int[]{3,7,11},12);
        jungle_leaves = new ChallengeBlock(Blocks.LEAVES,I18n.format("rbc.jungle_leaves"),new ItemStack(Blocks.LEAVES,1,3),new int[]{3,7,11},12);
        jungle_sapling = new ChallengeBlock(Blocks.SAPLING,I18n.format("rbc.jungle_sapling"),new ItemStack(Blocks.SAPLING,1,3),new int[]{3,11},12);
        jungle_wood_planks = new ChallengeBlock(Blocks.PLANKS.getStateFromMeta(3),I18n.format("rbc.jungle_wood_planks"),new ItemStack(Blocks.PLANKS,1,3),12);
        acacia_wood = new ChallengeBlock(Blocks.LOG2,I18n.format("rbc.acacia_wood"),new ItemStack(Blocks.LOG2,1,0),new int[]{0,4,8},12);
        acacia_leaves = new ChallengeBlock(Blocks.LEAVES2,I18n.format("rbc.acacia_leaves"),new ItemStack(Blocks.LEAVES2,1,0),new int[]{0,4,8},12);
        acacia_planks = new ChallengeBlock(Blocks.PLANKS.getStateFromMeta(4),I18n.format("rbc.acacia_planks"),new ItemStack(Blocks.PLANKS,1,4),12);
        terracotta_1 = new ChallengeBlock(Blocks.WHITE_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_2 = new ChallengeBlock(Blocks.ORANGE_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_3 = new ChallengeBlock(Blocks.MAGENTA_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_4 = new ChallengeBlock(Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_5 = new ChallengeBlock(Blocks.YELLOW_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_6 = new ChallengeBlock(Blocks.LIME_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_7 = new ChallengeBlock(Blocks.PINK_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_8 = new ChallengeBlock(Blocks.GRAY_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_9 = new ChallengeBlock(Blocks.SILVER_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_10 = new ChallengeBlock(Blocks.CYAN_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_11 = new ChallengeBlock(Blocks.PURPLE_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_12 = new ChallengeBlock(Blocks.BLUE_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_13 = new ChallengeBlock(Blocks.BROWN_GLAZED_TERRACOTTA,new int[]{0,1,2,3},12);
        terracotta_14 = new ChallengeBlock(Blocks.GREEN_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_15 = new ChallengeBlock(Blocks.RED_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        terracotta_16 = new ChallengeBlock(Blocks.BLACK_GLAZED_TERRACOTTA,new int[]{0,1,2,3},4);
        ice = new ChallengeBlock(Blocks.ICE,6);
        pumpkin = new ChallengeBlock(Blocks.PUMPKIN,5);
        pumpkin_lamp = new ChallengeBlock(Blocks.LIT_PUMPKIN,5);
        web = new ChallengeBlock(Blocks.WEB,10);
        end_portal = new ChallengeBlock(Blocks.END_PORTAL_FRAME,0,new int[]{0,1,2,3,4,5,6,7},20);
        end_stone = new ChallengeBlock(Blocks.END_STONE,19);
        end_stone_brick = new ChallengeBlock(Blocks.END_BRICKS,19);
        snow = new ChallengeBlock(Blocks.SNOW,10);
        dragon_skull = new ChallengeBlock(Blocks.SKULL.getStateFromMeta(1),I18n.format("rbc.dragon_skull"),new ItemStack(Items.SKULL,1,5),20);


        FileInputStream inputStream = new FileInputStream(Main.RBC_CONFIG_FILE);
        Properties properties = new Properties();
        properties.load(inputStream);

        if (!properties.isEmpty())  return;
        for (ChallengeBlock block : GAME_BLOCK_LIST)
        {
            int stateMeta = block.getBlock().getMetaFromState(block.getState());
            LogManager.getLogger().info(block.getBlock().getRegistryName() + "---" + stateMeta);
            properties.setProperty(block.getBlock().getRegistryName().toString(),stateMeta + "");
        }
        properties.store(new FileOutputStream(Main.RBC_CONFIG_FILE),"AUTO-GENERATED-RBC-BLOCK-FILE");

    }


    private static void initColor()
    {
        for (int i = 0; i <= 15 ; i++)
        {
            RBC_COLOR_LIST.add(i);
        }
    }
}
