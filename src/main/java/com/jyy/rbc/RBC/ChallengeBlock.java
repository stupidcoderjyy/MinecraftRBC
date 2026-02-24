package com.jyy.rbc.RBC;

import com.jyy.rbc.Init.RBCBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.util.Random;

import java.util.ArrayList;
import java.util.List;



public class ChallengeBlock
{
    private final Block block;
    private IBlockState state;
    private String name;
    private ItemStack renderItemStack;
    private int[] acceptedMeta;
    private List<Integer> color = new ArrayList<>();
    private int detectType;
    private String material;
    private int difficulty;

    public static final ChallengeBlock EMPTY = new ChallengeBlock();

    public ChallengeBlock(Block block,int difficulty)
    {
        this.block = block;
        this.state = block.getDefaultState();
        this.name = block.getLocalizedName();
        this.renderItemStack = new ItemStack(block);
        this.detectType = 0;
        this.difficulty = difficulty;
        RBCBlocks.GAME_BLOCK_LIST.add(this);
    }

    public ChallengeBlock()
    {
        this.block = Blocks.AIR;
        this.state = Blocks.AIR.getDefaultState();
        this.name = "";
        this.renderItemStack = ItemStack.EMPTY;
        this.detectType = 0;
        this.difficulty = 0;
    }

    public ChallengeBlock(IBlockState state,String name,ItemStack renderItemStack,int difficulty)
    {
        this.block = state.getBlock();
        this.state = state;
        this.name = name;
        this.renderItemStack = renderItemStack;
        this.detectType = 0;
        this.difficulty = difficulty;
        RBCBlocks.GAME_BLOCK_LIST.add(this);
    }

    public ChallengeBlock(Block block,String name,ItemStack renderItemStack,int[] acceptedMeta,int difficulty)
    {
        this.block = block;
        this.acceptedMeta = acceptedMeta;
        this.name = name;
        this.detectType = 1;
        this.state = block.getStateFromMeta(acceptedMeta[0]);
        this.renderItemStack = renderItemStack;
        this.difficulty = difficulty;
        RBCBlocks.GAME_BLOCK_LIST.add(this);
    }

    public ChallengeBlock(Block block,String material,List<Integer> colorRange,int difficulty)
    {
        this.block = block;
        this.state = block.getDefaultState();
        this.color = colorRange;
        this.detectType = 2;
        this.material = material;
        this.difficulty = difficulty;
        RBCBlocks.GAME_BLOCK_LIST.add(this);
    }

    public ChallengeBlock(Block block,int[] acceptedMeta,int difficulty)
    {
        this.block = block;
        this.state = block.getDefaultState();
        this.name = block.getLocalizedName();
        this.renderItemStack = new ItemStack(block);
        this.acceptedMeta = acceptedMeta;
        this.detectType = 1;
        this.difficulty = difficulty;
        RBCBlocks.GAME_BLOCK_LIST.add(this);
    }

    public ChallengeBlock(Block block,int renderMeta,int[] acceptedMeta,int difficulty)
    {
        this(block, acceptedMeta,difficulty);
        this.renderItemStack = new ItemStack(block,1,renderMeta);
    }

    public ChallengeBlock(Block block,ItemStack renderItemStack,int difficulty)
    {
        this(block,difficulty);
        this.renderItemStack = renderItemStack;
    }

    public ChallengeBlock(Block block,String name,int renderMeta,int[] acceptedMeta,int difficulty)
    {
        this(block, acceptedMeta,difficulty);
        this.name = name;
        this.acceptedMeta = acceptedMeta;
        this.renderItemStack = new ItemStack(block,1,renderMeta);
    }

    public ChallengeBlock(Block block, ItemStack renderItemStack, int[] acceptedMeta,int difficulty)
    {
        this(block,acceptedMeta,difficulty);
        this.renderItemStack = renderItemStack;
    }



    public IBlockState getState() { return state; }

    public Block getBlock() { return block; }

    public String getName()
    {
        return name;
    }

    public ItemStack getRenderItemStack() { return renderItemStack; }

    public int[] getAcceptedMeta() { return acceptedMeta; }

    public int getDetectType() { return detectType; }

    public List<Integer> getColorList() { return color; }

    public void setState(IBlockState state) { this.state = state; }

    public void setRenderItemStack(ItemStack renderItemStack) { this.renderItemStack = renderItemStack; }

    public void setName(String name) { this.name = name; }

    public String getMaterial() { return material; }

    public int getDifficulty() { return difficulty; }

    public static boolean isPassed(ChallengeBlock currentBlock, IBlockState state)
    {
        switch (currentBlock.detectType)
        {
            case 1:
                if (state.getBlock().equals(currentBlock.getBlock()))
                {
                    for (int i : currentBlock.getAcceptedMeta())
                    {
                        if (state == currentBlock.getBlock().getStateFromMeta(i))
                        {
                            return true;
                        }
                    }
                }
            case 0:
            case 2:
                return state == currentBlock.getState();
        }
        return false;
    }

    public static void decideColor(ChallengeBlock block,String material)
    {
        int length = block.getColorList().size();
        int meta = new Random().nextInt(length - 1);
        int colorMeta = block.getColorList().get(meta);
        block.setState(block.getBlock().getStateFromMeta(colorMeta));
        block.setRenderItemStack(new ItemStack(block.getBlock(),1,meta));
        block.setName(I18n.format("rbc.color."+meta ) + I18n.format("rbc." + material));
    }

    public static int getDifficulty(int round)
    {
        return Math.max(round - 1, 0);
    }

    public static Object getObjectFromJson(Object data,Object defaultData)
    {
        if (data == null)
        {
            return defaultData;
        }
        return data;
    }

}
