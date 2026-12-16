package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import xueluoanping.dtbetterend.family.BetterEndTreeFamily;
import xueluoanping.dtbetterend.family.TreeDragonTree;
import xueluoanping.dtbetterend.family.TreeLacugrove;
import xueluoanping.dtbetterend.family.TreeLucernia;
import xueluoanping.dtbetterend.family.TreePythadendron;
import xueluoanping.dtbetterend.family.TreeTenanea;

import java.util.ArrayList;
import java.util.List;

public class ModTrees {

	public static final List<TreeFamily> families = new ArrayList<>();

	public static BetterEndTreeFamily DRAGON_TREE;
	public static BetterEndTreeFamily LACUGROVE;
	public static BetterEndTreeFamily LUCERNIA;
	public static BetterEndTreeFamily PYTHADENDRON;
	public static BetterEndTreeFamily TENANEA;

	public static void create() {
		add(DRAGON_TREE = new TreeDragonTree());
		add(LACUGROVE = new TreeLacugrove());
		add(LUCERNIA = new TreeLucernia());
		add(PYTHADENDRON = new TreePythadendron());
		add(TENANEA = new TreeTenanea());
	}

	private static void add(BetterEndTreeFamily family) {
		families.add(family);
		family.registerSpecies(Species.REGISTRY);
	}

	public static void resolvePrimitives() {
		for (TreeFamily family : families) {
			((BetterEndTreeFamily) family).resolvePrimitives();
		}

		registerSaplingReplacer("betterendforge:dragon_tree_sapling", DRAGON_TREE.getCommonSpecies());
		registerSaplingReplacer("betterendforge:lacugrove_sapling", LACUGROVE.getCommonSpecies());
		registerSaplingReplacer("betterendforge:lucernia_sapling", LUCERNIA.getCommonSpecies());
		registerSaplingReplacer("betterendforge:pythadendron_sapling", PYTHADENDRON.getCommonSpecies());
		registerSaplingReplacer("betterendforge:tenanea_sapling", TENANEA.getCommonSpecies());
	}

	private static void registerSaplingReplacer(String blockName, Species species) {
		Block block = Block.getBlockFromName(blockName);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find sapling block {}", blockName);
			return;
		}
		for (net.minecraft.block.state.IBlockState state : block.getBlockState().getValidStates()) {
			com.ferreusveritas.dynamictrees.api.TreeRegistry.registerSaplingReplacer(state, species);
		}
	}

	public static void registerBlocks(IForgeRegistry<Block> registry) {
		List<Block> blocks = new ArrayList<>();
		for (TreeFamily family : families) {
			family.getRegisterableBlocks(blocks);
		}
		blocks.forEach(registry::register);
	}

	public static void registerItems(IForgeRegistry<Item> registry) {
		List<Item> items = new ArrayList<>();
		for (TreeFamily family : families) {
			family.getRegisterableItems(items);
		}
		items.forEach(registry::register);
	}

}
