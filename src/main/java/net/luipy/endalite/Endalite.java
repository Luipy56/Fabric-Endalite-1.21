package net.luipy.endalite;

import net.fabricmc.api.ModInitializer;
import net.luipy.endalite.block.ModBlocks;
import net.luipy.endalite.item.ModItemGroups;
import net.luipy.endalite.item.ModItems;
import net.luipy.endalite.loot.ModLoot;
import net.luipy.endalite.world.ModFeatures;
import net.luipy.endalite.world.ModWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Endalite implements ModInitializer {
	public static final String MOD_ID = "endalite";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModLoot.register();
		ModFeatures.register();
		ModWorldGeneration.register();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.register();
		LOGGER.info("Initialized {}", MOD_ID);
	}
}
