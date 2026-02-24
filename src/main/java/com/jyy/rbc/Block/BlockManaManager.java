package com.jyy.rbc.Block;

import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.Gui.GuiHandler;
import com.jyy.rbc.TileEntity.TEManaManager;
import com.jyy.rbc.Util.IHasModel;
import com.jyy.rbc.Util.Reference;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nullable;

public class BlockManaManager extends BlockContainer implements IHasModel
{
    public BlockManaManager(String name, Material material, CreativeTabs tab, SoundType sound, float hardness, float resistance, String toolClass, int level, float light)
    {
        super(material);
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(tab);
        this.setSoundType(sound);
        this.setHardness(hardness);
        this.setResistance(resistance);
        this.setHarvestLevel(toolClass,level);
        this.setLightLevel(light);

        //The same as BlockBase
        ModBlocks.BLOCKS.add(this);
        ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
    }

    @Override
    public void registerModels()
    {
        Main.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }

    @Nullable
    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta)
    {
        return new TEManaManager();
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state)
    {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        if (!worldIn.isRemote)
        {
            int x = pos.getX(), y = pos.getY(), z = pos.getZ();
            playerIn.openGui(Reference.MOD_ID, GuiHandler.MANA_MANAGER, worldIn, x, y, z);
        }
        return true;
    }

    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state)
    {
        TileEntity tileEntity = worldIn.getTileEntity(pos);
        Capability<IItemHandler> itemHandlerCapability = CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        IItemHandler slots = tileEntity.getCapability(itemHandlerCapability,EnumFacing.UP);


        Block.spawnAsEntity(worldIn,pos,slots.getStackInSlot(0));
        Block.spawnAsEntity(worldIn,pos,slots.getStackInSlot(1));
        Block.spawnAsEntity(worldIn,pos,slots.getStackInSlot(2));

        super.breakBlock(worldIn,pos,state);
    }

}
