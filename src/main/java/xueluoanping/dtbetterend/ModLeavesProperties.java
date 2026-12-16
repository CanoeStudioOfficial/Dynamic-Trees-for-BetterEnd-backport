package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.api.TreeRegistry;
import com.ferreusveritas.dynamictrees.api.cells.ICellKit;
import com.ferreusveritas.dynamictrees.blocks.LeavesPaging;
import xueluoanping.dtbetterend.leaves.BetterEndLeavesProperties;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

import java.util.HashMap;
import java.util.Map;

public class ModLeavesProperties {

	private static final Map<String, BetterEndLeavesProperties> MAP = new HashMap<>();

	public static BetterEndLeavesProperties DRAGON_TREE;
	public static BetterEndLeavesProperties LACUGROVE;
	public static BetterEndLeavesProperties LUCERNIA;
	public static BetterEndLeavesProperties PYTHADENDRON;
	public static BetterEndLeavesProperties TENANEA;

	public static void create() {
		ICellKit deciduous = TreeRegistry.findCellKit(DTBetterEnd.rl("deciduous"));
		if (deciduous == null) {
			deciduous = TreeRegistry.findCellKit(new net.minecraft.util.ResourceLocation("dynamictrees", "deciduous"));
		}
		ICellKit darkOak = TreeRegistry.findCellKit(new net.minecraft.util.ResourceLocation("dynamictrees", "darkoak"));

		DRAGON_TREE = register("dragon_tree", new BetterEndLeavesProperties(deciduous, 0, 4, null));
		LACUGROVE = register("lacugrove", new BetterEndLeavesProperties(darkOak, 0, 10, null));
		LUCERNIA = register("lucernia", new BetterEndLeavesProperties(darkOak, 0, 4, null));
		PYTHADENDRON = register("pythadendron", new BetterEndLeavesProperties(deciduous, 0, 4, null));
		TENANEA = register("tenanea", new BetterEndLeavesProperties(darkOak, 0, 4, null));

		LeavesPaging.buildAllForMod(DTBetterEnd.MODID,
			"dragon_tree", DRAGON_TREE,
			"lacugrove", LACUGROVE,
			"lucernia", LUCERNIA,
			"pythadendron", PYTHADENDRON,
			"tenanea", TENANEA
		);
	}

	private static BetterEndLeavesProperties register(String name, BetterEndLeavesProperties properties) {
		MAP.put(name, properties);
		return properties;
	}

	public static BetterEndLeavesProperties forFamily(String name) {
		return MAP.get(name);
	}

	public static void resolvePrimitives() {
		DRAGON_TREE.setPrimitiveLeaves(state("betterendforge:dragon_tree_leaves"));
		LACUGROVE.setPrimitiveLeaves(state("betterendforge:lacugrove_leaves"));
		LUCERNIA.setPrimitiveLeaves(state("betterendforge:lucernia_leaves"));
		PYTHADENDRON.setPrimitiveLeaves(state("betterendforge:pythadendron_leaves"));
		TENANEA.setPrimitiveLeaves(state("betterendforge:tenanea_leaves"));

		LUCERNIA.setOuterBlock(block("betterendforge:lucernia_outer_leaves"));
		TENANEA.setOuterBlock(block("betterendforge:tenanea_outer_leaves"));
	}

	private static Block block(String name) {
		Block block = Block.getBlockFromName(name);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find block {}", name);
		}
		return block;
	}

	private static IBlockState state(String name) {
		Block block = block(name);
		return block == null ? net.minecraft.init.Blocks.AIR.getDefaultState() : block.getDefaultState();
	}

}
