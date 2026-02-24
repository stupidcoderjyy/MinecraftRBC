package com.jyy.rbc.Item;

import com.jyy.rbc.Main;
import com.jyy.rbc.Util.IHasModel;
import com.jyy.rbc.Util.Reference;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import org.apache.logging.log4j.LogManager;

import javax.annotation.Nullable;
import java.util.List;

public class ItemIDCard extends ItemBase implements IHasModel
{
    public ItemIDCard(String name, CreativeTabs tab, int size)
    {
        super(name, tab, size);
        this.addPropertyOverride(new ResourceLocation(Reference.MOD_ID,"hasData"), (stack, world, entity) -> stack.hasTagCompound() ? 0 : 1);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn)
    {
        if (stack.hasTagCompound())
        {
            if (stack.getTagCompound().hasKey("name"))
            {
                String name = stack.getTagCompound().getString("name");
                stack.setStackDisplayName(TextFormatting.YELLOW + I18n.format("id_card_2") + name);
                return;
            }
            stack.setStackDisplayName(TextFormatting.AQUA + I18n.format("id_card_3"));
        }

    }

    @Override
    public void registerModels()
    {
        Main.proxy.registerItemRenderer(this, 0, "inventory");
    }

}
