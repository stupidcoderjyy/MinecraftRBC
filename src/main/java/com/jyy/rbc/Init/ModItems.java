package com.jyy.rbc.Init;

import com.jyy.rbc.Item.ItemBase;
import com.jyy.rbc.Item.ItemIDCard;
import com.jyy.rbc.Main;
import com.jyy.rbc.card.*;
import com.jyy.rbc.card.basic.*;
import com.jyy.rbc.card.functional.*;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public class ModItems
{
    public static final List<Item> ITEMS = new ArrayList<>();
    public static final List<CardBase> CARDS = new ArrayList<>();
    public static final List<CardBasicSkill> BASIC_SKILLS = new ArrayList<>();
    public static final Item DEBUG_INFO = new ItemBase("debug_info", Main.RBC,1);
    public static final Item SELECTOR = new ItemBase("selector",Main.RBC,1);

    public static final Item ID_CARD = new ItemIDCard("id_card",Main.RBC,1);
    public static final Item CARD_PASS = new CardPass(0);
    public static final Item CARD_EXTEND_ROUND_TIME_0 = new CardExtendTimeLimit(1);
    public static final Item CARD_DEBUG = new CardDebug(2);

    public static final Item MANA_SHARD = new CardManaShard(3);
    public static final Item LOOT_BAG = new CardLootBag(4);
    public static final Item M_MANA_SHARD = new CardMediumManaShard(5);
    public static final Item L_MANA_SHARD = new CardLargeManaShard(6);
    public static final Item ANVIL_TRAP = new CardAnvilTrap(7);
    public static final Item TNT_TRAP = new CardBasicBombTrap(8);
    public static final Item APPLE_OF_HARVEST = new CardAppleOfHarvest(9);
    public static final Item APPLE_OF_GOD = new CardAppleOfGod(10);
    public static final Item SUMMONER_1 = new CardAppleOfSummoner1(11);
    public static final Item SUMMONER_2 = new CardAppleOfSummoner2(12);
    public static final Item SUMMONER_3 = new CardAppleOfSummoner3(13);
    public static final Item PLAGIARIZER = new CardPlagiarizer(14);
    public static final Item WIZARD = new CardWizard(15);
    public static final Item ULTIMATE_KILLING = new CardUltimateKilling(16);
    public static final Item GOOD_EXCHANGE = new CardGoodExchange(17);

    //Card Basic Skill
    public static final Item BS_MANA = new CardBSMana(0);
    public static final Item BS_ARMOR = new CardBSArmor(1);
    public static final Item BS_DAMAGE = new CardBSDamage(2);
    public static final Item BS_EFFICIENCY = new CardBSEfficiency(3);
    public static final Item BS_LIFE = new CardBSLife(4);
}
