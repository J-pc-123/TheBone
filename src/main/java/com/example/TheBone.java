package com.example;

//import com.example.entity.ModEntities;
//import com.example.entity.custom.SkeletonChieftainEntity;
import com.example.item.ModItems;
//import com.example.util.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheBone implements ModInitializer {
	public static final String MOD_ID = "the-bone";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		ModItems.registerModItems();
//		ModLootTableModifiers.modifierLootTables();
//		FabricDefaultAttributeRegistry.register(ModEntities.SKELETON_CHIEFTAIN_ENTITY, SkeletonChieftainEntity.createSkeletonChieftainEntityAttributes());
	}
}