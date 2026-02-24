package com.jyy.rbc.Capability;

import com.jyy.rbc.Util.Reference;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;


@Mod.EventBusSubscriber
public class RBCDataProvider implements ICapabilitySerializable<NBTTagCompound>
{
    private final RBCData INSTANCE;
    private final Capability<RBCData> CAPABILITY;

    public static int originalMeta;

    public RBCDataProvider()
    {
        this.INSTANCE = new RBCData();
        this.CAPABILITY = CapabilityRegistryHandler.RBC_DATA;
    }

    @Override
    public boolean hasCapability(Capability<?> capability, EnumFacing facing)
    {
        return this.CAPABILITY.equals(capability);
    }

    @Override
    public <T> T getCapability(Capability<T> capability,EnumFacing facing)
    {
        return this.CAPABILITY.equals(capability) ? this.CAPABILITY.cast(this.INSTANCE):null;
    }

    @Override
    public NBTTagCompound serializeNBT()
    {
        return this.INSTANCE.serializeNBT();
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt)
    {
        this.INSTANCE.deserializeNBT(nbt);
    }


    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event)
    {
        if (event.getObject() instanceof EntityPlayer)
        {
            RBCDataProvider provider = new RBCDataProvider();
            event.addCapability(new ResourceLocation(Reference.MOD_ID+"rbc_data"),provider);
        }
    }
}
