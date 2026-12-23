package net.cinchtail.cinchssandycatacombs;

import net.cinchtail.cinchssandycatacombs.loot.ModLootTableModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CinchsSandyCatacombsNeoForge.MOD_ID)
public final class CinchsSandyCatacombsNeoForge {
	public static final String MOD_ID = "cinchssandycatacombs";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public CinchsSandyCatacombsNeoForge(IEventBus modEventBus) {
		CinchsSandyCatacombs.initialize(FMLPaths.CONFIGDIR.get());
		NeoForge.EVENT_BUS.register(ModLootTableModifiers.class);

		LOGGER.info("Cinch's Sandy Catacombs initialized on NeoForge 26.2");
	}
}