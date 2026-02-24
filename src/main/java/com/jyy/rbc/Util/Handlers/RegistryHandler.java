package com.jyy.rbc.Util.Handlers;

import com.jyy.rbc.Init.ModBlocks;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Init.ModSounds;
import com.jyy.rbc.TileEntity.*;
import com.jyy.rbc.Util.IHasModel;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class RegistryHandler
{
    //Item Registry Handler
    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event)
    {
        event.getRegistry().registerAll(ModItems.ITEMS.toArray(new Item[0]));
    }

    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event)
    {
        event.getRegistry().registerAll(ModBlocks.BLOCKS.toArray(new Block[0]));
        TileEntity.register(TEStorageBoxWood.ID,TEStorageBoxWood.class);
        TileEntity.register(TEStorageBoxIron.ID,TEStorageBoxIron.class);
        TileEntity.register(TEStorageBoxDiamond.ID,TEStorageBoxDiamond.class);
        TileEntity.register(TEStorageBoxGold.ID,TEStorageBoxGold.class);
        TileEntity.register(TEStorageBoxUltimate.ID,TEStorageBoxUltimate.class);
        TileEntity.register(TEManaManager.ID,TEManaManager.class);
    }

    @SubscribeEvent
    public static void onModelRegister(ModelRegistryEvent event)
    {
        for (Item item : ModItems.ITEMS)
        {
            if (item instanceof IHasModel)
            {
                ((IHasModel)item).registerModels();
            }
        }

        for (Block block : ModBlocks.BLOCKS)
        {
            ((IHasModel)block).registerModels();
        }
    }

    //Music Registry Handler
    @SubscribeEvent
    public static void onSoundRegister(final RegistryEvent.Register<SoundEvent> event)
    {
        ModSounds.SOUNDS.forEach(sound -> event.getRegistry().register(sound));
    }


}
