package com.dipo33.moneymod.init;

import net.minecraftforge.oredict.OreDictionary;

public class ModOreDictionary {

    public static void registerOreDicts() {
        OreDictionary.registerOre("moneyDipo", ModItems.cent1);
        OreDictionary.registerOre("moneyDipo", ModItems.cent2);
        OreDictionary.registerOre("moneyDipo", ModItems.cent5);
        OreDictionary.registerOre("moneyDipo", ModItems.cent10);
        OreDictionary.registerOre("moneyDipo", ModItems.cent20);
        OreDictionary.registerOre("moneyDipo", ModItems.cent50);
        OreDictionary.registerOre("moneyDipo", ModItems.euro1);
        OreDictionary.registerOre("moneyDipo", ModItems.euro2);
        OreDictionary.registerOre("moneyDipo", ModItems.euro5);
        OreDictionary.registerOre("moneyDipo", ModItems.euro10);
        OreDictionary.registerOre("moneyDipo", ModItems.euro20);
        OreDictionary.registerOre("moneyDipo", ModItems.euro50);
        OreDictionary.registerOre("moneyDipo", ModItems.euro100);
        OreDictionary.registerOre("moneyDipo", ModItems.euro200);
        OreDictionary.registerOre("moneyDipo", ModItems.euro500);
    }
}