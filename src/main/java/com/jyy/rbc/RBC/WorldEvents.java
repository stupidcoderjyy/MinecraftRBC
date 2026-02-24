package com.jyy.rbc.RBC;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.Util.Reference;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryTable;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;


@Mod.EventBusSubscriber(modid = Reference.MOD_ID)
public class WorldEvents
{
    @SubscribeEvent
    public static void serverChat(ServerChatEvent event)
    {
        String msg = event.getMessage();
        if (msg.startsWith("rbc_pass"))
        {
            String pass_msg = msg.substring(msg.indexOf("rbc_pass") + "rbc_pass".length());
            TextComponentString components2 = (TextComponentString) (new TextComponentString(pass_msg)).setStyle(new Style().setBold(true).setColor(TextFormatting.AQUA));
            event.setComponent(components2);
        }
        else if (msg.startsWith("rbc_card"))
        {
            String card_msg = msg.substring(msg.indexOf("rbc_card") + "rbc_card".length());
            TextComponentString components2 = (TextComponentString) (new TextComponentString(card_msg)).setStyle(new Style().setBold(true).setColor(TextFormatting.DARK_GRAY));
            event.setComponent(components2);
        }
        else if (msg.startsWith("rbc_fail"))
        {
            String fail_msg = msg.substring(msg.indexOf("rbc_fail") + "rbc_fail".length());
            TextComponentString components2 = (TextComponentString) (new TextComponentString(fail_msg)).setStyle(new Style().setBold(true).setColor(TextFormatting.DARK_RED));
            event.setComponent(components2);
        }
        else if (msg.startsWith("rbc_win"))
        {
            String win_msg = msg.substring(msg.indexOf("rbc_win") + "rbc_win".length());
            TextComponentString components2 = (TextComponentString) (new TextComponentString(win_msg)).setStyle(new Style().setBold(true).setColor(TextFormatting.GOLD));
            event.setComponent(components2);
        }
        else if (msg.startsWith("rbc_upgrade"))
        {
            String up_msg = msg.substring(msg.indexOf("rbc_upgrade") + "rbc_upgrade".length());
            event.setComponent(new TextComponentString(up_msg).setStyle(new Style().setBold(true).setColor(TextFormatting.GRAY)));
        }

    }
    private static BlockPos pos0 = new BlockPos(0,0,0);

    @SubscribeEvent
    public static void rightClick(PlayerInteractEvent.RightClickBlock event)
    {
        World world = event.getWorld();
        if (!world.isRemote)
        {
            EntityPlayer p = event.getEntityPlayer();
            ItemStack stack = p.getHeldItemMainhand();
            BlockPos pos = event.getPos();
            if (pos0 == pos)
            {
                return;
            }
            else
            {
                pos0 = pos;
            }
            Block block = event.getWorld().getBlockState(pos).getBlock();
            if (stack.getItem() == ModItems.SELECTOR && p.getActiveHand().equals(EnumHand.MAIN_HAND))
            {
                if (block.equals(Blocks.EMERALD_BLOCK))
                {
                    if (!stack.hasTagCompound())
                    {
                        NBTTagCompound compoundBase = new NBTTagCompound(), compoundStart = new NBTTagCompound();
                        compoundStart.setInteger("x",pos.getX());
                        compoundStart.setInteger("y",pos.getY());
                        compoundStart.setInteger("z",pos.getZ());
                        compoundBase.setTag("base", compoundStart);
                        stack.setTagCompound(compoundBase);


                    }
                    else
                    {
                        NBTTagCompound compound = stack.getTagCompound();
                        assert compound != null;
                        NBTTagCompound compoundStart = (NBTTagCompound) compound.getTag("base");
                        compoundStart.setInteger("x",pos.getX());
                        compoundStart.setInteger("y",pos.getY());
                        compoundStart.setInteger("z",pos.getZ());
                        if (p.isSneaking())
                        {
                            for (int x = 1 ; x <= 20 ; x ++)
                            {
                                for (int y = 1 ; y <= 20 ; y ++)
                                {
                                    for (int z = 1 ; z <= 20 ; z ++)
                                    {
                                        int x1 = x + pos.getX();
                                        int y1 = y + pos.getY();
                                        int z1 = z + pos.getZ();
                                        BlockPos pos1 = new BlockPos(x1,y1,z1);
                                        world.setBlockState(pos1,Blocks.AIR.getDefaultState());
                                    }
                                }
                            }
                        }
                    }
                    String msg = TextFormatting.BOLD + "base pos set ->" + pos.toString();
                    p.sendMessage(new TextComponentString(msg).setStyle(new Style().setColor(TextFormatting.GOLD)));
                    world.setBlockState(new BlockPos(pos.getX() + 1,pos.getY(),pos.getZ()),Blocks.DIAMOND_BLOCK.getDefaultState());
                    world.setBlockState(new BlockPos(pos.getX(),pos.getY(),pos.getZ() + 1),Blocks.GOLD_BLOCK.getDefaultState());



                }
                else
                {
                    if (!p.isSneaking())
                    {
                        if (stack.hasTagCompound())
                        {
                            NBTTagCompound compound = stack.getTagCompound();
                            assert compound != null;
                            NBTTagCompound compoundStart = (NBTTagCompound) compound.getTag("base");
                            int x = - compoundStart.getInteger("x") + pos.getX();
                            int y = - compoundStart.getInteger("y") + pos.getY();
                            int z = - compoundStart.getInteger("z") + pos.getZ();
                            String msg = TextFormatting.BOLD + "relative pos:(" + x + "," + y + "," + z + ")";
                            p.sendMessage(new TextComponentString(msg).setStyle(new Style().setColor(TextFormatting.AQUA)));
                        }
                    }
                    else
                    {
                        String msg = TextFormatting.BOLD + "Name:" + block.getRegistryName() + "  ,State Meta:" + block.getMetaFromState(world.getBlockState(pos));
                        p.sendMessage(new TextComponentString(msg).setStyle(new Style().setColor(TextFormatting.AQUA)));
                    }
                }
            }
        }
    }


    @SubscribeEvent
    public static void loot(LootTableLoadEvent event)
    {
        String name = event.getName().toString();

        String prefix = "minecraft:chests/";
        String prefix_1 = "minecraft:entities/";
        if (name.startsWith(prefix))
        {
            String file = name.substring(name.indexOf(prefix) + prefix.length()) + "_0";
            event.getTable().addPool(getInjectPool(file));
        }
        else if (name.startsWith(prefix_1))
        {
            String file = name.substring(name.indexOf(prefix_1) + prefix_1.length());
            event.getTable().addPool(getInjectPool(file));

        }
    }

    @SubscribeEvent
    public static void join(EntityJoinWorldEvent event)
    {
        World world = event.getWorld();
        if (!world.isRemote)
        {
            if (event.getEntity() instanceof EntityPlayerMP)
            {
                world.getMinecraftServer().getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerClient(RBCStuff.CLIENT_RESTART_AFTER_PLAYER_DYE)));
            }
        }
    }


    @SubscribeEvent
    public static void playerDie(LivingDeathEvent event)
    {
        if (!event.getEntity().world.isRemote)
        {
            Entity entity = event.getEntity();
            World world = entity.world;
            if (entity instanceof EntityPlayerMP) {
                world.getMinecraftServer().getPlayerList().sendPacketToAllPlayers(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerClient(RBCStuff.CLIENT_PAUSE_AFTER_PLAYER_DYE)));
            }
        }
    }

    private static LootPool getInjectPool(String entryName)
    {
        return new LootPool(new LootEntry[]{getInjectEntry(entryName, 1)}, new LootCondition[0], new RandomValueRange(1.0F), new RandomValueRange(0.0F, 1.0F), "rbc_inject_pool");
    }

    private static LootEntryTable getInjectEntry(String name, int weight)
    {
        return new LootEntryTable(new ResourceLocation("rbc", "inject/" + name), weight, 0, new LootCondition[0], "rbc_inject_entry");
    }



    @SubscribeEvent
    public static void PlayerTakeDamage(LivingDamageEvent event)
    {
        if (event.getEntity() instanceof EntityPlayer)
        {
            EntityPlayer p = (EntityPlayer) event.getEntity();
            World w = p.world;
            DamageSource s = event.getSource();
            if (!w.isRemote)
            {
                RBCData data = p.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
                assert data != null;
                if(data.fallProtection && s.equals(DamageSource.FALL))
                {
                    event.setAmount(0);
                }
            }

        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event)
    {
        EntityPlayer original = event.getOriginal();
        EntityPlayer target = event.getEntityPlayer();

        RBCData data = original.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        RBCData data1 = target.getCapability(CapabilityRegistryHandler.RBC_DATA,null);
        data1.fallProtection = data.fallProtection;
    }

}
