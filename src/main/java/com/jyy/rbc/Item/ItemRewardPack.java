package com.jyy.rbc.Item;

import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Main;
import com.jyy.rbc.Util.IHasModel;
import com.jyy.rbc.Util.Reference;
import net.minecraft.block.Block;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.util.Random;

import javax.annotation.Nullable;
import java.util.List;

public class ItemRewardPack extends ItemBase implements IHasModel
{
    public ItemRewardPack(String name, CreativeTabs tab, int size)
    {
        super(name, tab, size);
        this.addPropertyOverride(new ResourceLocation(Reference.MOD_ID,"level"), (stack, world, entity) ->
        {
            if (stack.hasTagCompound())
            {
                return stack.getTagCompound().getInteger("level");
            }
            return 0;
        });

    }

    @Override
    public void registerModels()
    {
        Main.proxy.registerItemRenderer(this, 0, "inventory");
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn)
    {
        if (stack.hasTagCompound())
        {
           int level = stack.getTagCompound().getInteger("level");
           String name = stack.getDisplayName();
           switch (level)
           {
               case 1:
                    stack.setStackDisplayName(TextFormatting.AQUA + name);
                    break;
               case 2:
                    stack.setStackDisplayName(TextFormatting.GOLD + name);
                    break;
               case 3:
                    stack.setStackDisplayName(TextFormatting.LIGHT_PURPLE + name);
                    break;
           }
        }

    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand)
    {
        if(!player.world.isRemote)
        {
            ItemStack stackMainHand = player.getHeldItemMainhand();
            if (stackMainHand.getItem() == this && stackMainHand.hasTagCompound())
            {
                int level = stackMainHand.getTagCompound().getInteger("level");
                ItemStack stack1 = getRewards(level),stack2 = getRewards(level),stack3 = getRewards(level);
                giveRewards(stack1,player);
                if (level == 2)
                {
                    giveRewards(stack2, player);
                }
                else if (level == 3)
                {
                    giveRewards(stack2, player);
                    giveRewards(stack3,player);
                }

            }
            player.getHeldItemMainhand().setCount(player.getHeldItemMainhand().getCount()-1);
        }
        return new ActionResult<>(EnumActionResult.PASS, player.getHeldItem(hand));
    }

    private static int getRandomInt(int min,int max)
    {
        return min + new Random().nextInt(max);
    }

    private static ItemStack getRewards(int level)
    {
        int random = new Random().nextInt(9999);
        switch (level)
        {
            case 1:  //wood
                if (random <= 3000)
                {
                    return rewardB(Blocks.LOG,10,20);
                }
                else if (random <= 6000)
                {
                    return rewardB(Blocks.STONE,5,20);
                }
                else if (random <= 7500)
                {
                    return rewardB(Blocks.TORCH,10,15);
                }
                else if (random <= 8000)
                {
                    return rewardI(Items.IRON_INGOT,4,6);
                }
                else if (random <= 9000)
                {
                    return rewardI(Items.APPLE,5,10);
                }
                else if (random <= 9500)
                {
                    return rewardB(Blocks.WOOL,3,5);
                }
                else if (random <= 9600)
                {
                    return new ItemStack(ModBlocks.GOLD_STORAGE_BOX,1);
                }
                break;
            case 2: //iron
                if (random <= 3000)
                {
                    return rewardI(Items.IRON_INGOT,10,30);
                }
                else if (random <= 6000)
                {
                    return rewardB(Blocks.IRON_ORE,10,30);
                }
                else if (random <= 7000)
                {
                    return new ItemStack(Items.GOLDEN_APPLE,getRandomInt(1,5),0);
                }
                else if (random <= 7200)
                {
                    return new ItemStack(Items.GOLDEN_APPLE,getRandomInt(1,2),1);
                }
                else if (random <= 7400)
                {
                    return rewardI(Items.DIAMOND,4,6);
                }
                else if (random <= 9000)
                {
                    return rewardI(Items.GOLD_INGOT,5,10);
                }
                else if (random <= 9200)
                {
                    return new ItemStack(Items.TOTEM_OF_UNDYING);
                }
                else if (random <= 9500)
                {
                    return new ItemStack(Items.DYE,getRandomInt(10,15), EnumDyeColor.BLUE.getDyeDamage());
                }
                else
                {
                    return rewardI(Items.REDSTONE,10,15);
                }

            case 3:
                if (random <= 2000)
                {
                    return rewardI(Items.DIAMOND,10,15);
                }
                else if (random <= 3000)
                {
                    return rewardB(Blocks.OBSIDIAN,20,30);
                }
                else if (random <= 4000)
                {
                    return rewardI(Items.GOLDEN_APPLE,5,10);
                }
                else if (random <= 4500)
                {
                    return new ItemStack(Items.GOLDEN_APPLE,getRandomInt(2,3),1);
                }
                else if (random <= 5500)
                {
                    return rewardI(Items.EMERALD,5,10);
                }
                else if (random <= 7500)
                {
                    return rewardB(Blocks.IRON_BLOCK,10,15);
                }
                else if (random <= 7600)
                {
                    return new ItemStack(ModBlocks.ULTIMATE_STORAGE_BOX);
                }
                else if (random <= 8200)
                {
                    return new ItemStack(Items.TOTEM_OF_UNDYING);
                }
                else if (random <= 9000)
                {
                    return rewardB(Blocks.REDSTONE_BLOCK,5,10);
                }
                else if (random <= 9800)
                {
                    return rewardB(Blocks.LAPIS_BLOCK,5,10);
                }
                break;

        }
        return ItemStack.EMPTY;
    }

    private static ItemStack rewardB(Block block,int min,int max)
    {
        return new ItemStack(block,getRandomInt(min,max),0);
    }

    private static ItemStack rewardI(Item item,int min,int max)
    {
        return new ItemStack(item,getRandomInt(min,max),0);
    }


    private static void giveRewards(ItemStack stack,EntityPlayer player)
    {
        int i = player.inventory.getFirstEmptyStack();
        if (i != -1)
        {
            player.inventory.addItemStackToInventory(stack);
        }
        else
        {
            player.dropItem(stack,true);
        }
    }

}
