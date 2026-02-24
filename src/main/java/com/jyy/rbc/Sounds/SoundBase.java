package com.jyy.rbc.Sounds;

import com.jyy.rbc.Init.ModSounds;
import com.jyy.rbc.Util.Reference;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

public class SoundBase extends SoundEvent
{
    private final int musicLength;

    public int getLength() { return musicLength; }

    public SoundBase(String name, int length)
    {
        super(new ResourceLocation(Reference.MOD_ID + ":" + name));
        setRegistryName(Reference.MOD_ID + ":" + name);
        ModSounds.SOUNDS.add(this);
        musicLength = length;
    }
}
