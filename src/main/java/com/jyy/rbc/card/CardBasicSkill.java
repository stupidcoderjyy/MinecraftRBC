package com.jyy.rbc.card;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Item.ItemBase;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.message.RBCBSEffectS;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.NetWork.message.bscard.BSClearTags;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.Util.IHasModel;
import com.jyy.rbc.Util.Reference;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;

public class CardBasicSkill extends ItemBase implements IBasicSkillCard, IHasModel
{
    private String name;
    private int maxLevel;

    public int getId() {
        return id;
    }

    private int id;

    public int getMaxLevel() {
        return maxLevel;
    }

    public String getName()
    {
        return name;
    }

    public CardBasicSkill(String name,int maxLevel,int id)
    {
        super(name, Main.RBC_BS, 1);
        this.name = name;
        this.maxLevel = maxLevel;

        addPropertyOverride(new ResourceLocation(Reference.MOD_ID,"level"),(stack, world, entity) ->
        {
            if (stack.hasTagCompound())
            {
                return stack.getTagCompound().getInteger("level");
            }
            return 1;
        });
        this.id = id;
        ModItems.BASIC_SKILLS.add(this);
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving)
    {
        return stack;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn)
    {
        ItemStack stack = playerIn.getHeldItemMainhand();

        if (handIn.equals(EnumHand.MAIN_HAND))
        {
            if(!stack.hasTagCompound())
            {
                NBTTagCompound nbt = new NBTTagCompound();
                nbt.setInteger("level", 1);
                stack.setTagCompound(nbt);
            }
            if (worldIn.isRemote)
            {
                RBCMain.skillCard = this;
                assert stack.getTagCompound() != null;
                int level = stack.getTagCompound().getInteger("level");

                if (!RBCMain.isSkillCardUsed || level != RBCMain.cardLevel)
                {
                    if (level == 1)
                    {
                        playerIn.sendMessage(new TextComponentString("skill card activated").setStyle(new Style().setColor(TextFormatting.GRAY).setBold(true)));
                    }
                    else
                    {
                        worldIn.sendPacketToServer(new CPacketChatMessage("rbc_upgrade"+playerIn.getName() + I18n.format("rbc.info.upgrade")));
                    }
                    executeBSC(level, worldIn, ((EntityPlayerSP) playerIn));
                    sendPacketToServer(new RBCBSEffectS(getId()),worldIn);
                    sendPacketToServer(new BSClearTags(),worldIn);
                    RBCMain.isSkillCardUsed = true;
                }
                RBCMain.cardLevel = level;
            }
            else
            {
                clearSkillCard((EntityPlayerMP) playerIn,stack);
            }
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
    }

    @Override
    public void executeBSC(int level, World world, EntityPlayerSP playerSP)
    {

    }

    @Override
    public void executeBSS(int level, World world, EntityPlayerMP playerMP)
    {

    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn)
    {
        renderText(stack,tooltip);
    }

    @Override
    public void renderText(ItemStack stack, List<String> toolTip)
    {
        CardBasicSkill cardBasicSkill = (CardBasicSkill) stack.getItem();
        String warnInfo = TextFormatting.RED + I18n.format("cardBS.warn");

        if (!stack.hasTagCompound())
        {
            toolTip.add(warnInfo);
            String info = TextFormatting.ITALIC + I18n.format("cardBS." + cardBasicSkill.getName() +"_1" +  ".info");
            toolTip.add(info);

        }
        else
        {
            assert stack.getTagCompound() != null;
            int level = stack.getTagCompound().getInteger("level");
            String levelInfo = TextFormatting.RED + (I18n.format("cardBS.level_info") + level + "/" + getMaxLevel());
            String info = TextFormatting.ITALIC + I18n.format("cardBS." + cardBasicSkill.getName() +"_" + level + ".info");


            switch (level)
            {
                case 2:
                    stack.setStackDisplayName(TextFormatting.AQUA + stack.getDisplayName());
                    break;
                case 3:
                    stack.setStackDisplayName(TextFormatting.LIGHT_PURPLE + stack.getDisplayName());
                    break;
                case 4:
                    stack.setStackDisplayName(TextFormatting.GOLD + stack.getDisplayName());
                    break;
                case 5:
                    stack.setStackDisplayName(TextFormatting.GREEN + stack.getDisplayName());
                    break;
            }


            if (!stack.getTagCompound().hasKey("not_activated"))
            {
                toolTip.add(info);
                toolTip.add(levelInfo);
            }
            else
            {
                toolTip.add(warnInfo);
                toolTip.add(info);
            }
        }


    }

    @Override
    public void clearEffectsC(World world, EntityPlayerSP playerSP) {

    }

    @Override
    public void clearEffectsS(World world, EntityPlayerMP playerMP) {

    }


    private void clearSkillCard(EntityPlayerMP playerMP,ItemStack heldCard)
    {
        for (ItemStack stack : playerMP.inventory.mainInventory)
        {
            if (stack.getItem().equals(heldCard.getItem())) continue;
            if (stack.getItem() instanceof CardBasicSkill)
            {
                stack.setCount(0);
            }
        }
    }

    public double getAttributeValue(IAttribute attributes, EntityPlayer player)
    {
        return player.getEntityAttribute(attributes).getBaseValue();
    }

    public void setAttributeValue(IAttribute attributes,EntityPlayer player,double value)
    {
        player.getEntityAttribute(attributes).setBaseValue(value);
    }

    @SideOnly(Side.CLIENT)
    public RBCData getData(EntityPlayerSP playerSP)
    {
        return playerSP.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
    }

    public int getUpgradeCost(int nextLevel)
    {
        return 15 * nextLevel;
    }

    public static CardBasicSkill getFromID(int id)
    {
        if (id > -1)
        {
            return ModItems.BASIC_SKILLS.get(id);
        }
        return null;
    }

    public static int getLevel(ItemStack cardStack)
    {
        if (cardStack.hasTagCompound())
        {
            return cardStack.getTagCompound().getInteger("level");
        }
        return 0;
    }

    public void sendPacketToServer(IMessage message, World world)
    {
        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(message));
    }
}
