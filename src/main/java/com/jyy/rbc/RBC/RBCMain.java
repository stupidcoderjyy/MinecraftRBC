package com.jyy.rbc.RBC;

import com.jyy.rbc.Capability.CapabilityRegistryHandler;
import com.jyy.rbc.Capability.RBCData;
import com.jyy.rbc.Init.ModItems;
import com.jyy.rbc.Init.ModSounds;
import com.jyy.rbc.Init.RBCBlocks;
import com.jyy.rbc.Main;
import com.jyy.rbc.NetWork.RBCStuff;
import com.jyy.rbc.NetWork.message.*;
import com.jyy.rbc.Sounds.SoundBase;
import com.jyy.rbc.Util.JMap;
import com.jyy.rbc.Util.Reference;
import com.jyy.rbc.card.CardBase;
import com.jyy.rbc.card.CardBasicSkill;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.util.Random;

import java.util.*;

@Mod.EventBusSubscriber
public class RBCMain
{
    private static final ResourceLocation TEXTURE = new ResourceLocation(Reference.MOD_ID + ":textures/gui/overlay.png");
    //private static int difficulty = 0;
    private static int tickLeft = 7 * 60 * 20;
    private static List<ChallengeBlock> ALL_BLOCKS;
    private static int secondLimit = 0;
    private static int gameRound;
    private static ChallengeBlock requiredBlock;
    private static World world;
    private static long worldTimePost;
    private static int client_state = 0;
    private static int mana;
    private static int maxMana;
    public static boolean isMutiPlayerMode = false;

    private static boolean playSound = false;
    private static SoundEvent soundEvent;
    private static int playTime = 0;
    private static int musicLength;
    private static float originalSoundLevel;


    public static List<CardBase> PASSIVE_EFFECTS = new ArrayList<>();
    public static List<CardBase> USED_CARDS = new ArrayList<>();
    public static List<ChallengeBlock> ACTUAL_BLOCK_LIST = new ArrayList<>();
    public static List<CardBase> REBORN_CARDS = new ArrayList<>();
    public static JMap<Integer,Integer> EFFECTS = new JMap<>();


    //TODO: ====attributes====
    public static double knockBack_resistance = 0.0D;
    public static double movement_speed = 0.0D;
    public static double damage = 0.0D;
    public static double attack_speed = 0.0D;
    public static double armor = 0.0D;
    public static double armor_toughness = 0.0D;
    public static double luck = 0.0D;
    public static double max_health = 0.0D;

    public static CardBasicSkill skillCard = null;
    public static int cardLevel = 0;
    public static boolean isSkillCardUsed = false;

    public static int manaCostPara = 0;


    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void renderGame0(RenderGameOverlayEvent.Pre event)
    {
        Minecraft.getMinecraft().gameSettings.gammaSetting = 2.5F;
    }



    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void renderGame(RenderGameOverlayEvent.Post event) throws Exception
    {
        Minecraft minecraft = Minecraft.getMinecraft();
        world = minecraft.world;
        if (RenderGameOverlayEvent.ElementType.ALL.equals(event.getType()))
        {
            EntityPlayerSP player = minecraft.player;
            GlStateManager.enableBlend();
            ItemStack currentItem = player.inventory.getCurrentItem();
            ScaledResolution resolution = event.getResolution();
            int width = resolution.getScaledWidth(), height = resolution.getScaledHeight();
            minecraft.getTextureManager().bindTexture(TEXTURE);
            RBCData data = Objects.requireNonNull(player.getCapability(CapabilityRegistryHandler.RBC_DATA, null));
            int meta = data.getMessageMeta();
            long worldTimePre = world.getWorldTime();

            /*
             * messageMeta
             *  0 --> game not started
             *  1 --> game pass
             *  2 --> game failed
             *  3 --> game started (normal state)
             *  4 --> game start
             *  -2 --> rbc end
             *  5 --> game waiting
             *  6 --> player win
             *  7 --> prelude and select basic skill
             *  8 --> waiting for player to reborn
             */
            switch (meta)
            {
                case 0://TODO ===== GAME NOT STARTED =====
                    if (client_state != 0)
                    {
                        data.setMessageMeta(client_state);
                        data.setTickLeft(tickLeft);
                        data.setSecondLimit(secondLimit);
                        data.setGameRound(gameRound);
                        data.setMana(mana);
                        data.setMaxMana(maxMana);

                        for (CardBase c : REBORN_CARDS)
                        {
                            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCSelfRebornEffectS(c.getId())));
                        }

                        List<Integer> POTION_ID = EFFECTS.getKeyList();
                        List<Integer> LEVELS = EFFECTS.getDataList();
                        int size = POTION_ID.size();
                        for (int i = 0 ; i < size ; i ++)
                        {
                            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCPotionEffectS(POTION_ID.get(i),LEVELS.get(i))));
                        }

                        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCPlayerAttributesIntegrationS(knockBack_resistance,movement_speed,damage,attack_speed,armor,armor_toughness,luck,max_health)));
                    }
                    playSound = false;
                    break;
                case 3://TODO ====== MAIN LOOP =====
                    //RBC Main Loop   Phase 1: Basic data alteration and block detection
                    BlockPos targetPos = new BlockPos(player.posX, player.posY - 1, player.posZ);
                    IBlockState state = world.getBlockState(targetPos);
                    if (ChallengeBlock.isPassed(requiredBlock, state))
                    {
                        data.setMessageMeta(1);
                    }

                    if (tickLeft <= 0)
                    {
                        data.setMessageMeta(2);
                        client_state = 0;
                    }

                    if (worldTimePre != worldTimePost)
                    {
                        tickLeft = data.setTickLeft(data.getTickLeft() - 1);
                        maxMana = data.getMaxMana();
                        worldTimePost = worldTimePre;
                        if (worldTimePre % 1200 == 0 )
                        {
                            if(data.getMana() < data.getMaxMana())
                            {
                                data.setMana(data.getMana() + 1);
                            }
                        }
                        if (data.getMana() > data.getMaxMana())
                        {
                            data.setMana(data.getMaxMana());
                        }

                        int id = data.getCardToBeProcessed();
                        if (id != -1)
                        {
                            CardBase c = RBCUtil.getCardFromID(id).getInstance();
                            world.sendPacketToServer(new CPacketChatMessage("rbc_card" + player.getName() + I18n.format("rbc.info.use_card") + I18n.format("item." + c.getName() + ".name")));
                            if (c.isMatchEffect())
                            {
                                REBORN_CARDS.add(c);
                            }

                            if (c.getDelay() == 0 )
                            {
                                c.executeC(world,player,data);
                                if (c.getDuration() != 0)
                                {
                                    c.setDelay(1);
                                }
                                else
                                {
                                    USED_CARDS.add(c);
                                    data.setCardToBeProcessed(-1);
                                    break;
                                }
                            }
                            PASSIVE_EFFECTS.add(c);
                            USED_CARDS.add(c);
                            data.setCardToBeProcessed(-1);
                        }
                    }



                    //RBC Main Loop   Phase 2:extra data alteration

                    //RBC Main Loop   Phase 3 : render game data into the screen
                    //All data should be altered before this stage
                    minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 100, 0, 0, getTextureY(data.getGameRound()), 163, 22);
                    GlStateManager.disableBlend();
                    minecraft.ingameGUI.drawTexturedModalRect(0 , 0, 0, 59, 135, 15);

                    //render mana bar
                    int manaBarWidth = Math.round((data.getMana() / (float) data.getMaxMana()) * 92);
                    minecraft.ingameGUI.drawTexturedModalRect(35 , 5, 0, 74, manaBarWidth, 5);


                    //Time bar rendering
                    int length = Math.round((tickLeft / (float) (data.getSecondLimit() * 20)) * 52);
                    if (tickLeft >= 5600)
                    {
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 22, 10, 0, 35, length, 2);
                    }
                    else if (tickLeft >= 4200)
                    {
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 22, 10, 0, 37, length, 2);
                    }
                    else if (tickLeft >= 1200)
                    {
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 22, 10, 0, 39, length, 2);
                    }
                    else
                    {
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 22, 10, 0, 41, length, 2);
                        renderEffectInfo(minecraft,width,height);
                        minecraft.ingameGUI.drawString(minecraft.fontRenderer, String.valueOf(Math.round(tickLeft / 20F)),width/2 -22,height - 250,0xffffff);

                    }
                    renderEffectInfo(minecraft,width,height);
                    GlStateManager.enableBlend();
                    GlStateManager.enableLighting();
                    GlStateManager.enableDepth();

                    renderItemIcon(requiredBlock.getRenderItemStack(), width / 2 - 96, 3);
                    drawString(minecraft.fontRenderer, requiredBlock.getName(), width / 2 - 77, 6, 0xffb900);
                    drawString(minecraft.fontRenderer,data.getMana() + "/" + data.getMaxMana() , 5,3,0x00e2ef);

                    if (currentItem.getItem().equals(ModItems.DEBUG_INFO))
                    {
                        drawString(minecraft.fontRenderer, "time left:  " + StringUtils.ticksToElapsedTime(tickLeft), width / 2 + 80, height - 246, 0xff0000);
                        drawString(minecraft.fontRenderer, "time limit:" + StringUtils.ticksToElapsedTime(data.getSecondLimit() * 20), width / 2 + 150, height - 246, 0xffffff);
                        drawString(minecraft.fontRenderer, "required block:" + requiredBlock.getName(), width / 2 - 225, height - 246, 0xffffff);
                        drawString(minecraft.fontRenderer, "game round:" + data.getGameRound(), width / 2 + 150, height - 230, 0xffffff);
                    }

                    mana = data.getMana();
                    client_state = 3;
                    break;
                case 2: //TODO ===== FAIL =====
                    world.sendPacketToServer(new CPacketChatMessage("rbc_fail" + player.getName() + I18n.format("rbc.info.fail")));
                    if (isMutiPlayerMode)
                    {
                        //multi-player mode failing
                        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerServer(RBCStuff.SERVER_FAIL)));
                        data.setMessageMeta(-2);
                    }
                    else
                    {
                        //single-player mode failing
                        RBCUtil.endGameAndClearData(data);
                    }

                    break;
                case 1: //TODO ===== PASS =====
                    //pre (do stuff according to the last round)
                    world.playSound(player, player.getPosition(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 1.0F, 1.0F);
                    world.sendPacketToServer(new CPacketChatMessage("rbc_pass" + player.getName() + I18n.format("rbc.info.pass")));
                    data.setGameRound(data.getGameRound() + 1);
                    gameRound = data.getGameRound();
                    //post (prepare for the next round)
                    if (requiredBlock == RBCBlocks.dragon_skull)
                    {
                        data.setMessageMeta(6);
                        break;
                    }
                    else

                    requiredBlock = ACTUAL_BLOCK_LIST.get(gameRound - 1);
                    tickLeft = secondLimit * 20;
                    data.setSecondLimit(secondLimit);
                    data.setTickLeft(tickLeft);

                    if (requiredBlock.getDetectType() == 2)
                    {
                        ChallengeBlock.decideColor(requiredBlock, requiredBlock.getMaterial());
                    }
                    //decide the following state of the current player (wait or restart)
                    if (isMutiPlayerMode)
                    {
                        if (data.getWait() == 0)
                        {
                            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerServer(RBCStuff.SERVER_WAIT)));
                            data.setWait(1);
                            data.setMessageMeta(5);
                        }
                        else
                        {
                            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerServer(RBCStuff.SERVER_RESTART)));
                            data.setMessageMeta(3);
                            data.setWait(0);
                        }
                    }
                    else
                    {
                        data.setMessageMeta(3);
                    }
                    //ending stage
                    if (PASSIVE_EFFECTS.size() != 0)
                    {
                        List<CardBase> temporaryList = new ArrayList<>();
                        PASSIVE_EFFECTS.stream().filter(c -> c.getDelay() == 1).filter(c -> c.getDuration() > 1).forEach((CardBase c) ->
                        {
                            c.setDuration(c.getDuration() - 1);
                            temporaryList.add(c);
                        });

                        PASSIVE_EFFECTS.stream().filter(c -> c.getDelay() == 1).forEach((CardBase c) ->
                        {
                            c.executeC(world,player,data);

                        });

                        PASSIVE_EFFECTS.stream().filter(c -> c.getDelay() > 1).forEach((CardBase c) ->
                        {
                            c.setDelay(c.getDelay() - 1);
                            temporaryList.add(c);
                        });

                        PASSIVE_EFFECTS = temporaryList;
                    }
                    break;
                case 4: //TODO ===== INITIALIZATION ======
                    //pre-init
                    USED_CARDS.clear();
                    PASSIVE_EFFECTS.clear();
                    requiredBlock = ChallengeBlock.EMPTY;
                    EFFECTS.clear();
                    RBCBlocks.GAME_BLOCK_LIST.clear();
                    RBCBlocks.RBC_COLOR_LIST.clear();
                    skillCard = null;
                    manaCostPara = 0;
                    //init
                    RBCBlocks.init();
                    ALL_BLOCKS = RBCBlocks.GAME_BLOCK_LIST;
                    //post-init
                    ACTUAL_BLOCK_LIST = initGameBlockList();

                    //finish
                    if (data.getSecondLimit() < 60) data.setSecondLimit(7*60);
                    tickLeft = data.setTickLeft(data.getSecondLimit() * 20);
                    secondLimit = data.getSecondLimit();
                    gameRound = data.setGameRound(data.getStartRound());
                    data.setMana(0);
                    data.setMessageMeta(7);
                    data.setMaxMana(100);
                    requiredBlock = ACTUAL_BLOCK_LIST.get(gameRound - 1);
                    if (requiredBlock.getDetectType() == 2)
                    {
                        ChallengeBlock.decideColor(requiredBlock, requiredBlock.getMaterial());
                    }

                    String[] msg = new String[]{I18n.format("rbc.info.block"),I18n.format("rbc.info.start_0")+ data.getStartRound() + I18n.format("rbc.info.start_1")+ data.getSecondLimit() + I18n.format("rbc.info.sec"),I18n.format("rbc.info.block")};
                    for (String message : msg)
                    {
                        player.sendMessage(RBCUtil.getBoldText(message, TextFormatting.GOLD));
                    }
                    break;
                case 5://TODO ===== WAIT FOR PLAYERS =====
                    drawString(minecraft.fontRenderer, I18n.format("rbc.info.wait"), width / 2 - 77, 6, 0xFFFFFF);
                    client_state = 5;
                    if (player.getHeldItem(EnumHand.MAIN_HAND).getItem() instanceof CardBase)
                    {
                        drawString(minecraft.fontRenderer, I18n.format("rbc.info.warn"),width / 2 - 77,height/2,0xff0000);
                    }
                    if (data.getWait() == 0)
                    {
                        data.setMessageMeta(3);
                    }
                    break;
                case -2://TODO ====CLEAR DATA====
                    USED_CARDS.clear();
                    PASSIVE_EFFECTS.clear();
                    requiredBlock = ChallengeBlock.EMPTY;
                    REBORN_CARDS.clear();
                    RBCBlocks.GAME_BLOCK_LIST.clear();
                    RBCBlocks.RBC_COLOR_LIST.clear();
                    data.setMessageMeta(0);
                    client_state = 0;
                    if (skillCard != null)
                    {
                        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCClearSkillEffectS(skillCard.getId())));
                        skillCard.clearEffectsC(world,player);
                        skillCard = null;
                        isSkillCardUsed = false;
                    }
                    clearAttributes();
                    break;
                case 6://TODO: ====PLAYER WIN====
                    world.sendPacketToServer(new CPacketChatMessage("rbc_win" + player.getName() + I18n.format("rbc.info.win")));
                    if (isMutiPlayerMode)
                    {
                        //multi-player mode failing
                        world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerServer(RBCStuff.SERVER_FAIL)));
                        data.setMessageMeta(-2);
                    }
                    else
                    {
                        //single-player mode failing
                        RBCUtil.endGameAndClearData(data);
                    }
                    break;
                case 7://TODO ===PRELUDE===
                    if (!playSound)
                    {
                        minecraft.getSoundHandler().stopSounds();
                        originalSoundLevel = minecraft.gameSettings.getSoundLevel(SoundCategory.MUSIC);
                        minecraft.gameSettings.setSoundLevel(SoundCategory.MUSIC,0);
                        int musicID = new Random().nextInt(ModSounds.SOUNDS.size());
                        if (data.getPassiveMusic() == 0)
                        {
                            data.setMusic_id(musicID);
                        }
                        else
                        {
                            data.setPassiveMusic(0);
                        }
                        ISound prelude = getRecord(getSoundFromID(data.getMusic_id()));
                        soundEvent = getSoundFromID(data.getMusic_id());
                        minecraft.getSoundHandler().update();
                        minecraft.getSoundHandler().playSound(prelude);
                        playTime = 0;
                        if (isMutiPlayerMode)
                        {
                            world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMusicS(data.getMusic_id())));
                        }
                        musicLength = ((SoundBase)soundEvent).getLength();
                        playSound = true;
                        client_state = 7;
                    }
                    else
                    {
                        if (worldTimePre != worldTimePost)
                        {
                            playTime ++;
                            worldTimePost = worldTimePre;
                            if (playTime > musicLength * 20)
                            {
                                minecraft.gameSettings.setSoundLevel(SoundCategory.MUSIC,originalSoundLevel);
                                playSound = false;
                                if (isMutiPlayerMode)
                                {
                                    world.sendPacketToServer(RBCMessage.INSTANCE.getPacketFrom(new RBCMessage.Player.PlayerServer(RBCStuff.SERVER_STOP_MUSIC_AND_START_GAME)));
                                }
                                data.setMessageMeta(3);
                                if (skillCard == null)
                                {
                                    skillCard = (CardBasicSkill) ModItems.BS_MANA;
                                }
                                return;
                            }

                            if (minecraft.gameSettings.getSoundLevel(SoundCategory.MUSIC) != 0.0F)
                            {
                                minecraft.gameSettings.setSoundLevel(SoundCategory.MUSIC,0.0F);
                            }
                        }
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 100, 0, 0, 166, 163, 22);
                        int length_music = Math.round(((musicLength * 20 - playTime) / (float) ( musicLength * 20 )) * 52);
                        minecraft.ingameGUI.drawTexturedModalRect(width / 2 - 22, 10, 0, 35, length_music, 2);
                        drawString(minecraft.fontRenderer, I18n.format("rbc.info.select_bs"), width / 2 - 90, 7, 0xc7ebff);
                    }
                    break;
                case 8:
                    drawString(minecraft.fontRenderer, "GAME PAUSED : Waiting For Player To Reborn", width / 2 - 90, 7, 0xff0000);
                    break;
            }
        }
    }
    @SideOnly(Side.CLIENT)
    private static ISound getRecord(SoundEvent event)
    {
        return PositionedSoundRecord.getMasterRecord(event,1.0F);
    }


    @SideOnly(Side.CLIENT)
    public static void renderItemIcon(ItemStack renderStack,int x,int y)
    {
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        Minecraft.getMinecraft().getRenderItem().renderItemAndEffectIntoGUI(renderStack,x, y);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
    }

    @SideOnly(Side.CLIENT)
    public static void drawString(FontRenderer fontRenderer,String text,int x,int y,int color)
    {
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        GuiIngame ingameGUI = Minecraft.getMinecraft().ingameGUI;
        ingameGUI.drawString(fontRenderer,text,x,y,color);
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
    }

    @SideOnly(Side.CLIENT)
    private static void renderEffectInfo(Minecraft minecraft,int x,int y)
    {
        int length0 = PASSIVE_EFFECTS.size();
        for (int i = 0 ; i < length0 ; i++)
        {
            CardBase c = PASSIVE_EFFECTS.get(i);
            int infoStartY = Math.round(y * ( 1 / 3F) + 18 * i);
            int infoStartX = x - 59;
            GlStateManager.disableColorMaterial();
            renderItemIcon(new ItemStack(RBCUtil.getCardFromID(c.getId())),infoStartX,infoStartY + 2);
            String delay =  "DE-" + c.getDelay() + " DU-" + c.getDuration();
            drawString(minecraft.fontRenderer,delay,infoStartX + 17,infoStartY + 7,0x00dce8);;
            GlStateManager.enableColorMaterial();

        }
    }

    private static int getTextureY(int gameRound)
    {
        if (gameRound <= 5)
        {
            return 97;
        }
        else if (gameRound <= 38)
        {
            return 120;
        }
        return 143;
    }

    private static List<ChallengeBlock> initGameBlockList()
    {
        List<ChallengeBlock> temp_list = new ArrayList<>();
        List<ChallengeBlock> final_list = new ArrayList<>();
        for(int round = 1 ; round <= 30 ; round ++)
        {
            int difficulty = ChallengeBlock.getDifficulty(round);
            ALL_BLOCKS.stream().filter(b -> b.getDifficulty() <= difficulty).forEach(temp_list::add);
            int size = temp_list.size();
            if (round == 3)
            {
                final_list.add(RBCBlocks.netherrack);
            }
            else if (round == 29)
            {
                final_list.add(RBCBlocks.end_stone);
            }
            else if (round == 30)
            {
                final_list.add(RBCBlocks.dragon_skull);
            }
            else
            {
                final_list.add(temp_list.get(new Random().nextInt(size - 1)));
            }
            temp_list.clear();
        }
        return final_list;
    }

    private static SoundEvent getSoundFromID(int id) throws Exception
    {
        if (id >= ModSounds.SOUNDS.size()) throw new Exception("id higher than the bound!");
        return ModSounds.SOUNDS.get(id);
    }

    public static void clearAttributes()
    {
        knockBack_resistance = 0.0D;
        movement_speed = 0.0D;
        damage = 0.0D;
        attack_speed = 0.0D;
        armor = 0.0D;
        armor_toughness = 0.0D;
        luck = 0.0D;
        max_health = 0.0D;
    }
}

