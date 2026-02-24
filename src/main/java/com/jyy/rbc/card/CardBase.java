package com.jyy.rbc.card;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.RBC.RBCMain;
import com.jyy.rbc.Util.IHasModel;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;


public class CardBase extends ItemFood implements IHasModel,ICardExecutable
{
    private int delay;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;

    public boolean isMatchEffect() {
        return isMatchEffect;
    }

    private boolean isMatchEffect;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    private int duration;
    private int manaCost;
    private String name;
    private EnumCardRarity rarity;



    public CardBase(String name, int healAmount, float saturation, int delay, int manaCost, boolean isMatchEffect, EnumCardRarity rarity, int duration, int id)
    {
        super(healAmount,saturation,false);
        this.setUnlocalizedName(name);
        this.setRegistryName(name);
        this.setAlwaysEdible();
        this.delay = delay;
        this.manaCost = manaCost;
        this.rarity = rarity;
        this.name = name;
        this.isMatchEffect = isMatchEffect;
        this.duration = duration;
        this.id = id;
        this.setCreativeTab(Main.RBC_CARDS);
        ModItems.ITEMS.add(this);
        ModItems.CARDS.add(this);
    }

    public CardBase()
    {
        super(0,0.0F,false);
    }

    public int getDelay()
    {
        return delay;
    }

    public int getManaCost()
    {
        return manaCost;
    }

    public String getName() { return name; }


    public EnumCardRarity getRarity() { return rarity; }

    public void setDelay(int delay) { this.delay = delay; }


    @Override
    protected void onFoodEaten(ItemStack stack, World world, EntityPlayer player)
    {
        RBCData data = player.getCapability(CapabilityRegistryHandler.RBC_DATA, null);
        assert data != null;
        if (world.isRemote)
        {
            int manaCost = getActualCost(this);
            if (data.getMana() >= manaCost)
            {
                data.setMana(data.getMana() - manaCost);
                data.setCardToBeProcessed(id);
            }
        }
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
        this.renderText(stack,tooltip);
    }

    @Override
    public void executeC(World world, EntityPlayerSP playerSP, RBCData data)
    {

    }

    @Override
    public void executeRebornC(World world, EntityPlayerSP playerSP, RBCData data) {

    }

    @Override
    public void executeS(World world, EntityPlayerMP playerMP) throws IOException {

    }

    @Override
    public void executeRebornS(World world, EntityPlayerMP playerMP) {

    }

    @Override
    @SideOnly(Side.CLIENT)
    public void renderText(ItemStack stack, List<String> toolTip)
    {
        CardBase card = (CardBase) stack.getItem();
        String info = TextFormatting.ITALIC + I18n.format("card." + card.getName() + ".info");
        toolTip.add(info);
        String cardCost = TextFormatting.YELLOW + (TextFormatting.BOLD + I18n.format("rbc.card_info_teller.cost") + getActualCost(card));
        String cardDelay_0 = TextFormatting.LIGHT_PURPLE + (TextFormatting.BOLD + I18n.format("rbc.card_info_teller.delay_0") + card.getDelay());
        String cardDelay_1 = TextFormatting.BOLD + I18n.format("rbc.card_info_teller.delay_1");
        String cardCreativeOnly = TextFormatting.DARK_RED + I18n.format("rbc.card_info_teller.creative_only") + TextFormatting.BOLD;
        toolTip.add(cardCost);
        if (card.getDelay() == 0)
        {
            toolTip.add(cardDelay_1);
        }
        else
        {
            toolTip.add(cardDelay_0);
        }

        if (card.getRarity() == EnumCardRarity.CREATIVE_ONLY)
        {
            toolTip.add(cardCreativeOnly);
        }

        stack.setStackDisplayName(card.getRarity().getRenderColor() + I18n.format("item." + card.getName() + ".name"));
    }

    @Override
    public CardBase getInstance() throws InstantiationException, NoSuchMethodException, InvocationTargetException, IllegalAccessException
    {
        Constructor constructor = getClass().getConstructor(int.class);
        return (CardBase) constructor.newInstance(getId());
    }


    public void sendPacketToServer(IMessage message,World world)
    {
        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(message));
    }

    public double getAttributeValue(IAttribute attributes, EntityPlayer player)
    {
        return player.getEntityAttribute(attributes).getBaseValue();
    }

    public void setAttributeValue(IAttribute attributes,EntityPlayer player,double value)
    {
        player.getEntityAttribute(attributes).setBaseValue(value);
    }

    public void giveStacks(int count, EntityPlayerMP playerMP)
    {
        ItemStack stack = new ItemStack(this,count);
        if (!playerMP.addItemStackToInventory(stack))
        {
            playerMP.world.spawnEntity(new EntityItem(playerMP.world,playerMP.posX,playerMP.posY,playerMP.posZ,stack));
        }
    }

    @SideOnly(Side.CLIENT)
    public int getActualCost(CardBase cardBase)
    {
        return Math.max(cardBase.manaCost - RBCMain.manaCostPara,0);
    }
}
