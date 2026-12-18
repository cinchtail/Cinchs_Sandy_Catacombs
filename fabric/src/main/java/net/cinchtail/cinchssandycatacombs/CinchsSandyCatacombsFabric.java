package net.cinchtail.cinchssandycatacombs;

import net.cinchtail.cinchssandycatacombs.loot.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CinchsSandyCatacombsFabric implements ModInitializer {
	public static final String MOD_ID = "cinchssandycatacombs";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CinchsSandyCatacombs.initialize(FabricLoader.getInstance().getConfigDir());
		ModLootTableModifiers.modifyLootTables();

		LOGGER.info("Cinch's Sandy Catacombs initialized on Fabric 26.2.");
	}
}