package com.jyy.rbc.Block;

import com.jyy.rbc.Block.BBHelper.BoundingBox;
import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.Gui.GuiHandler;
import com.jyy.rbc.TileEntity.*;
import com.jyy.rbc.Util.IHasModel;
import com.jyy.rbc.Util.Reference;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;


import javax.annotation.Nullable;
import java.util.List;
import java.util.Random;

public class BlockStorageBox extends BlockContainer implements IHasModel
{
    public static final AxisAlignedBB BOUNDING_BOX = new BoundingBox(0.125D,0D,0.125D,0.875D,0.75D,0.875D);

    private EnumStorageBoxType type;

    public EnumStorageBoxType getType() { return type; }

    public BlockStorageBox(Material material, SoundType soundType, EnumStorageBoxType type,String toolClass,int level,float hardness,float resistance)
    {
        super(material);
        this.type = type;
        setCreativeTab(Main.RBC);
        setUnlocalizedName(type.name);
        setRegistryName(type.name);
        setSoundType(soundType);
        ModBlocks.BLOCKS.add(this);
        setHarvestLevel(toolClass,level);
        setHardness(hardness);
        setResistance(resistance);
        ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));

    }

    @Override
    public boolean isOpaqueCube(IBlockState state)
    {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state)
    {
        return false;
    }

    @Override
    public void registerModels()
    {
        Main.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos)
    {
        return BOUNDING_BOX;
    }

    @Override
    public void addCollisionBoxToList(IBlockState state, World worldIn, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, Entity entityIn, boolean p_185477_7_)
    {
        addCollisionBoxToList(pos, entityBox, collidingBoxes, BOUNDING_BOX);
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        if (!worldIn.isRemote)
        {
            if (playerIn.getActiveHand() == EnumHand.MAIN_HAND)
            {
                if (playerIn.getHeldItemMainhand().getItem() != Items.STICK)
                {
                    int x = pos.getX(), y = pos.getY(), z = pos.getZ();
                    switch (this.getType())
                    {
                        case WOOD:
                            playerIn.openGui(Reference.MOD_ID, GuiHandler.WOODEN_STORAGE_BOX, worldIn, x, y, z);
                            break;
                        case IRON:
                            playerIn.openGui(Reference.MOD_ID, GuiHandler.IRON_STORAGE_BOX, worldIn, x, y, z);
                            break;
                        case DIAMOND:
                            playerIn.openGui(Reference.MOD_ID, GuiHandler.DIAMOND_STORAGE_BOX, worldIn, x, y, z);
                            break;
                        case GOLD:
                            playerIn.openGui(Reference.MOD_ID, GuiHandler.GOLDEN_STORAGE_BOX, worldIn, x, y, z);
                            break;
                        case ULTIMATE:
                            playerIn.openGui(Reference.MOD_ID, GuiHandler.ULTIMATE_STORAGE_BOX, worldIn, x, y, z);
                            break;
                    }
                }
                else
                {
                    TileEntity tileEntity = worldIn.getTileEntity(pos);
                    ItemStack drop = getStackFromTE(tileEntity);
                    if (drop != ItemStack.EMPTY)
                    {
                        NBTTagCompound compound = new NBTTagCompound();
                        tileEntity.writeToNBT(compound);
                        compound.removeTag("x");
                        compound.removeTag("y");
                        compound.removeTag("z");
                        compound.removeTag("id");
                        compound.setString("name",getTypeFromTE(tileEntity).getName());
                        drop.setTagCompound(compound);
                        worldIn.spawnEntity(new EntityItem(worldIn, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, drop));
                        worldIn.removeTileEntity(pos);
                        worldIn.destroyBlock(pos,false);
                    }

                }

            }
        }
        return true;
    }

    @Override
    public void onBlockPlacedBy(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack)
    {
        if (stack.hasTagCompound())
        {
            NBTTagCompound compound = stack.copy().getTagCompound();
            if (compound.hasKey("name"))
            {
                TileEntity te = getTEFromName(compound.getString("name"));
                compound.setInteger("x", pos.getX());
                compound.setInteger("y", pos.getY());
                compound.setInteger("z", pos.getZ());
                compound.setString("id", getIDFromName(compound.getString("name")));
                te.readFromNBT(compound);
                te.validate();
                worldIn.setTileEntity(pos,te);
            }
        }
    }

    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state)
    {
        if (!worldIn.isRemote)
        {
            TileEntity tileEntity = worldIn.getTileEntity(pos);
            ItemStack drop = getStackFromTE(tileEntity);
            if (drop != ItemStack.EMPTY)
            {
                NBTTagCompound compound = new NBTTagCompound();
                tileEntity.writeToNBT(compound);
                compound.removeTag("x");
                compound.removeTag("y");
                compound.removeTag("z");
                compound.removeTag("id");
                compound.setString("name", getTypeFromTE(tileEntity).getName());
                drop.setTagCompound(compound);
                worldIn.spawnEntity(new EntityItem(worldIn, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, drop));
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune)
    {
        return null;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state)
    {
        return EnumBlockRenderType.MODEL;
    }


    @Nullable
    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta)
    {
        switch (this.getType())
        {
            case WOOD:
                return new TEStorageBoxWood();
            case IRON:
                return new TEStorageBoxIron();
            case DIAMOND:
                return new TEStorageBoxDiamond();
            case GOLD:
                return new TEStorageBoxGold();
            case ULTIMATE:
                return new TEStorageBoxUltimate();
        }
        return null;
    }

    public ItemStack getStackFromTE(TileEntity te)
    {
        if (te instanceof TEStorageBoxWood)
        {
            return new ItemStack(ModBlocks.WOODEN_STORAGE_BOX);
        }
        else if (te instanceof TEStorageBoxIron)
        {
            return new ItemStack(ModBlocks.IRON_STORAGE_BOX);
        }
        else if (te instanceof TEStorageBoxGold)
        {
            return new ItemStack(ModBlocks.GOLD_STORAGE_BOX);
        }
        else if (te instanceof TEStorageBoxDiamond)
        {
            return new ItemStack(ModBlocks.DIAMOND_STORAGE_BOX);
        }
        else if (te instanceof TEStorageBoxUltimate)
        {
            return new ItemStack(ModBlocks.ULTIMATE_STORAGE_BOX);
        }
        return ItemStack.EMPTY;
    }

    public EnumStorageBoxType getTypeFromTE(TileEntity te)
    {
        if (te instanceof TEStorageBoxWood)
        {
            return EnumStorageBoxType.WOOD;
        }
        else if (te instanceof TEStorageBoxIron)
        {
            return EnumStorageBoxType.IRON;
        }
        else if (te instanceof TEStorageBoxGold)
        {
            return EnumStorageBoxType.GOLD;
        }
        else if (te instanceof TEStorageBoxDiamond)
        {
            return EnumStorageBoxType.DIAMOND;
        }
        return EnumStorageBoxType.ULTIMATE;
    }

    public TileEntity getTEFromName(String name)
    {
        if(name.equals("wooden_storage_box"))
        {
            return new TEStorageBoxWood();
        }
        else if (name.equals("iron_storage_box"))
        {
            return new TEStorageBoxIron();
        }
        else if (name.equals(EnumStorageBoxType.GOLD.getName()))
        {
            return new TEStorageBoxGold();
        }
        else if (name.equals(EnumStorageBoxType.DIAMOND.getName()))
        {
            return new TEStorageBoxDiamond();
        }
        return new TEStorageBoxUltimate();
    }

    public String getIDFromName(String name)
    {
        if(name.equals("wooden_storage_box"))
        {
            return TEStorageBoxWood.ID;
        }
        else if (name.equals("iron_storage_box"))
        {
            return TEStorageBoxIron.ID;
        }
        else if (name.equals(EnumStorageBoxType.GOLD.getName()))
        {
            return TEStorageBoxGold.ID;
        }
        else if (name.equals(EnumStorageBoxType.DIAMOND.getName()))
        {
            return TEStorageBoxDiamond.ID;
        }
        return TEStorageBoxUltimate.ID;
    }

}
