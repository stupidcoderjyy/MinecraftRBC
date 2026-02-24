package com.jyy.rbc.Capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.util.Constants;

import javax.annotation.Nullable;

public class CapabilityRegistryHandler
{
    public static void register()
    {
        CapabilityManager.INSTANCE.register(RBCData.class, new Capability.IStorage<RBCData>()
        {
            @Nullable
            @Override
            public NBTBase writeNBT(Capability<RBCData> capability, RBCData instance, EnumFacing side)
            {
                return instance.serializeNBT();
            }

            @Override
            public void readNBT(Capability<RBCData> capability, RBCData instance, EnumFacing side, NBTBase nbt)
            {
                if (nbt instanceof NBTTagCompound)
                {
                    instance.deserializeNBT((NBTTagCompound) nbt);
                }
            }
        },RBCData::new);
    }

    @CapabilityInject(RBCData.class)
    public static Capability<RBCData> RBC_DATA;
}
