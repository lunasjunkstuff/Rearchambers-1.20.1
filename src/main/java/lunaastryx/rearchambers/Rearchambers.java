package lunaastryx.rearchambers;

import lunaastryx.rearchambers.block.ModBlocks;
import lunaastryx.rearchambers.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Rearchambers implements ModInitializer {
	public static final String MOD_ID = "rearchambers";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}