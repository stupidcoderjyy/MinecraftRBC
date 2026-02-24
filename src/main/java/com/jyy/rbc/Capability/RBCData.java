package com.jyy.rbc.Capability;


import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class RBCData implements INBTSerializable<NBTTagCompound>
{
    //Client data
    private int startRound;
    private int secondLimit;
    private int gameRound;
    private int tickLeft;
    private int messageMeta;
    private int wait;
    private int cardToBeProcessed;
    private int potionEffectToBeAdded;
    private int passiveMusic;
    private int music_id;
    private int maxMana;
    private int mana;

    //Server data
    public boolean fallProtection = false;






    public int getPotionEffectToBeAdded()
    {
        return potionEffectToBeAdded;
    }

    public void setPotionEffectToBeAdded(int potionEffectToBeAdded)
    {
        this.potionEffectToBeAdded = potionEffectToBeAdded;
    }


    public int getPassiveMusic() {
        return passiveMusic;
    }

    public void setPassiveMusic(int passiveMusic) {
        this.passiveMusic = passiveMusic;
    }


    public int getMusic_id() {
        return music_id;
    }

    public void setMusic_id(int music_id) {
        this.music_id = music_id;
    }


    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
    }

    public int getMaxMana() {
        return maxMana;
    }


    public int getMana() {
        return mana;
    }

    public int setMana(int mana) {
        this.mana = mana;
        return mana;
    }


    public int getCardToBeProcessed() {
        return cardToBeProcessed;
    }

    public void setCardToBeProcessed(int cardToBeProcessed) {
        this.cardToBeProcessed = cardToBeProcessed;
    }

    public RBCData()
    {
        this.gameRound = 1;
        this.tickLeft = 0;
        this.messageMeta = 0;
        this.startRound = 1;
        this.secondLimit = 0;
        this.wait = 0;
        this.mana = 0;
        this.maxMana = 100;
        this.cardToBeProcessed = -1;
    }


    public int setGameRound(int gameRound) {
        this.gameRound = gameRound;
        return gameRound;
    }

    public int getGameRound() {
        return gameRound;
    }

    public int getTickLeft() {
        return tickLeft;
    }

    public int setTickLeft(int tickLeft) {
        this.tickLeft = tickLeft;
        return tickLeft;
    }

    public int getMessageMeta() {
        return messageMeta;
    }

    public void setMessageMeta(int messageMeta) {
        this.messageMeta = messageMeta;
    }

    public int getSecondLimit() { return secondLimit; }

    public int getStartRound() { return startRound; }

    public void setSecondLimit(int secondLimit) { this.secondLimit = secondLimit; }

    public void setStartRound(int startRound) { this.startRound = startRound; }

    public int getWait() { return wait; }

    public void setWait(int wait) { this.wait = wait; }

    @Override
    public NBTTagCompound serializeNBT()
    {
        NBTTagCompound compound = new NBTTagCompound();
        compound.setInteger("round",this.gameRound);
        compound.setInteger("second_limit",this.secondLimit);
        compound.setInteger("tick",this.tickLeft);
        compound.setInteger("meta",this.messageMeta);
        compound.setInteger("start",this.startRound);
        compound.setInteger("wait",this.wait);
        compound.setInteger("mana",this.mana);
        compound.setInteger("maxMana",this.maxMana);
        return compound;
    }

    @Override
    public void deserializeNBT(NBTTagCompound compound)
    {
        this.secondLimit = compound.getInteger("second_limit");
        this.startRound = compound.getInteger("start");
        this.gameRound = compound.getInteger("round");
        this.tickLeft = compound.getInteger("tick");
        this.messageMeta = compound.getInteger("meta");
        this.wait = compound.getInteger("wait");
        this.mana = compound.getInteger("mana");
        this.maxMana = compound.getInteger("maxMana");
    }
}
