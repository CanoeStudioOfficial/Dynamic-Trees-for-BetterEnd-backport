package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.blocks.BlockDynamicLeaves;
import com.ferreusveritas.dynamictrees.blocks.LeavesPaging;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
	modid = DTBetterEnd.MODID,
	name = DTBetterEnd.NAME,
	version = DTBetterEnd.VERSION,
	acceptedMinecraftVersions = "[1.12,1.13)",
	dependencies = "required-after:dynamictrees;required-after:betterendforge"
)
public class DTBetterEnd {

	public static final String MODID = "dtbetterend";
	public static final String NAME = "Dynamic Trees for Better End";
	public static final String VERSION = "1.0.0";

	public static final Logger LOGGER = LogManager.getLogger(MODID);

	@Mod.Instance(MODID)
	public static DTBetterEnd instance;

	@SidedProxy(
		clientSide = "xueluoanping.dtbetterend.ProxyClient",
		serverSide = "xueluoanping.dtbetterend.ProxyCommon"
	)
	public static ProxyCommon proxy;

	@Mod.EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		MinecraftForge.EVENT_BUS.register(this);

		if (com.ferreusveritas.dynamictrees.trees.Species.REGISTRY == null) {
			LOGGER.error("Dynamic Trees species registry is not available, skipping registration.");
			return;
		}

		ModSoils.createAdjectives();
		ModGrowthLogic.register();
		ModLeavesProperties.create();
		ModTrees.create();

		proxy.preInit(event);
	}

	@Mod.EventHandler
	public void init(FMLInitializationEvent event) {
		ModTrees.resolvePrimitives();
		ModLeavesProperties.resolvePrimitives();
		ModSoils.registerSoils();
		ModEvents.register();

		proxy.init(event);
	}

	@Mod.EventHandler
	public void postInit(net.minecraftforge.fml.common.event.FMLPostInitializationEvent event) {
		ModFeatureCanceller.cancel();
	}

	@SubscribeEvent
	public void registerBlocks(RegistryEvent.Register<Block> event) {
		ModTrees.registerBlocks(event.getRegistry());
		LeavesPaging.getLeavesMapForModId(MODID).values().forEach(event.getRegistry()::register);
	}

	@SubscribeEvent
	public void registerItems(RegistryEvent.Register<Item> event) {
		ModTrees.registerItems(event.getRegistry());
	}

	@SubscribeEvent
	public void registerBiomePopulator(com.ferreusveritas.dynamictrees.api.WorldGenRegistry.BiomeDataBasePopulatorRegistryEvent event) {
		event.register(new com.ferreusveritas.dynamictrees.worldgen.BiomeDataBasePopulatorJson(rl("worldgen/default.json")));
	}

	public static ResourceLocation rl(String path) {
		return new ResourceLocation(MODID, path);
	}

	public static void log(Object... objects) {
		StringBuilder builder = new StringBuilder();
		for (Object object : objects) {
			builder.append(object).append(' ');
		}
		LOGGER.debug(builder.toString());
	}

}
