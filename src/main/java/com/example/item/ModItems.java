package com.example.item;

import com.example.TheBone;
//import com.example.item.custom.Bone_Bow;
//import com.example.item.custom.Bone_Bow;
import com.example.item.custom.Bone_Bow;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item MARROW=registerItem("marrow",new Item(new Item.Settings()));
    public static final Item BONE_BOW= registerItem("bone_bow",new Bone_Bow(new Item.Settings().maxDamage(768)));

    private static void addItemsToItemGroup_MARROW(FabricItemGroupEntries fabricItemGroupEntries) {
        fabricItemGroupEntries.add(MARROW);
    }
    private static void addItemsToItemGroup_BONE_BOW(FabricItemGroupEntries fabricItemGroupEntries) {
        fabricItemGroupEntries.add(BONE_BOW);
    }
    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,new Identifier(TheBone.MOD_ID, name),item);
    }
    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToItemGroup_MARROW);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToItemGroup_BONE_BOW);
    }
}
