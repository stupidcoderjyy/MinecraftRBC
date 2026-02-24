package com.jyy.rbc;


import com.google.common.collect.ImmutableList;
import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.NetWork.NetWorkRegistryHandler;
import com.jyy.rbc.NetWork.message.RBCMessage;
import com.jyy.rbc.Proxy.CommonProxy;
import com.jyy.rbc.RBC.RBCOre;
import com.jyy.rbc.Tabs.RBCBasicSkillCards;
import com.jyy.rbc.Tabs.RBCCards;
import com.jyy.rbc.Tabs.RandomBlockChallenge;
import com.jyy.rbc.Util.Reference;
import com.jyy.rbc.command.CommandRBC;
import com.jyy.rbc.command.CommandSet;
import com.jyy.rbc.structure.loot.ModLoots;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

import java.io.File;
import java.util.List;

@Mod(modid = Reference.MOD_ID,name = Reference.NAME,version = Reference.VERSION)
public class Main
{
    public static File CONFIG_DIR,RBC_CONFIG_FILE;

    private static final List<String> TABLES = ImmutableList.of("inject/abandoned_mineshaft", "inject/desert_pyramid", "inject/jungle_temple", "inject/simple_dungeon", "inject/spawn_bonus_chest", "inject/stronghold_corridor", "inject/village_blacksmith");


    @Mod.Instance
    public static Main instance;

    @SidedProxy(clientSide = Reference.CLIENT_PROXY_CLASS, serverSide = Reference.COMMON_PROXY_CLASS)
    public static CommonProxy proxy;


    @Mod.EventHandler
    public static void preInit(FMLPreInitializationEvent event) throws Exception
    {
        NetWorkRegistryHandler.register();
        CapabilityRegistryHandler.register();
        RBCMessage.register();

        CONFIG_DIR = new File(event.getModConfigurationDirectory(), Reference.NAME);

        if (!CONFIG_DIR.exists())
        {
            CONFIG_DIR.mkdirs();
        }

        RBC_CONFIG_FILE = new File(CONFIG_DIR, "rbc.properties");
        if (!RBC_CONFIG_FILE.exists()) RBC_CONFIG_FILE.createNewFile();
    }

    @Mod.EventHandler
    public static void init(FMLInitializationEvent event)
    {

    }

    @Mod.EventHandler
    public static void postInit(FMLPostInitializationEvent event)
    {
        RBCOre.init();
        ModLoots.init();
    }

    public static CreativeTabs RBC = new RandomBlockChallenge();
    public static CreativeTabs RBC_CARDS = new RBCCards();
    public static CreativeTabs RBC_BS = new RBCBasicSkillCards();

    @Mod.EventHandler
    private void serverStarting( final FMLServerStartingEvent evt )
    {
        evt.registerServerCommand(new CommandRBC());
        evt.registerServerCommand(new CommandSet());
    }
}
