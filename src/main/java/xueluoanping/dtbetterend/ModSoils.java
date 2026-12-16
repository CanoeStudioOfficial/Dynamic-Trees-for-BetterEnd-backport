package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.systems.DirtHelper;
import net.minecraft.block.Block;

public class ModSoils {

	public static final String MOSS_OR_DUST = "moss_or_dust";
	public static final String SHADOW_GRASS = "shadow_grass";
	public static final String RUTISCUS = "rutiscus";
	public static final String PINK_MOSS = "pink_moss";
	public static final String CHORUS_NYLIUM = "chorus_nylium";

	public static void createAdjectives() {
		create(MOSS_OR_DUST);
		create(SHADOW_GRASS);
		create(RUTISCUS);
		create(PINK_MOSS);
		create(CHORUS_NYLIUM);
	}

	private static void create(String name) {
		if (DirtHelper.getSoilFlags(name) == 0) {
			DirtHelper.createNewAdjective(name);
		}
	}

	public static void registerSoils() {
		register("betterendforge:end_moss", MOSS_OR_DUST);
		register("betterendforge:endstone_dust", MOSS_OR_DUST);
		register("betterendforge:shadow_grass", SHADOW_GRASS);
		register("betterendforge:rutiscus", RUTISCUS);
		register("betterendforge:pink_moss", PINK_MOSS);
		register("betterendforge:chorus_nylium", CHORUS_NYLIUM);
	}

	private static void register(String blockName, String adjective) {
		Block block = Block.getBlockFromName(blockName);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find soil block {}", blockName);
			return;
		}
		DirtHelper.registerSoil(block, adjective);
	}

}
