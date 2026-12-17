package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.api.treedata.ILeavesProperties;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchBasic;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.blocks.BlockSurfaceRoot;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModLeavesProperties;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;

import java.util.List;

public class BetterEndTreeFamily extends TreeFamily {

	private final BlockSurfaceRoot surfaceRoot;
	private IBlockState primitiveStrippedLog = Blocks.AIR.getDefaultState();

	public BetterEndTreeFamily(String path) {
		super(DTBetterEnd.rl(path));
		this.surfaceRoot = new BlockSurfaceRoot(Material.WOOD, DTBetterEnd.MODID + ":" + path + "_root");
		// 必须把树叶属性关联回所属树家族，否则砍树时 isCompatibleLeaves 判定失败，树叶不会被摧毁也不会加入倒树动画
		getCommonLeaves().setTree(this);
	}

	@Override
	public BlockBranch createBranch() {
		String name = DTBetterEnd.MODID + ":" + getName().getPath() + "_branch";
		return isThick() ? new BlockBranchThick(Material.WOOD, name) : new BlockBranchBasic(Material.WOOD, name);
	}

	@Override
	public boolean isThick() {
		return true;
	}

	@Override
	public int getMaxSignalDepth() {
		switch (getName().getPath()) {
			case "dragon_tree":
			case "lacugrove":
				return 80;
			case "pythadendron":
				return 64;
			case "lucernia":
			case "tenanea":
			default:
				return 32;
		}
	}

	@Override
	public List<Block> getRegisterableBlocks(List<Block> blockList) {
		super.getRegisterableBlocks(blockList);
		blockList.add(surfaceRoot);
		return blockList;
	}

	@Override
	public ILeavesProperties getCommonLeaves() {
		return ModLeavesProperties.forFamily(getName().getPath());
	}

	@Override
	public BlockSurfaceRoot getSurfaceRoots() {
		return surfaceRoot;
	}

	public void resolvePrimitives() {
		String path = getName().getPath();
		IBlockState log = state("betterendforge:" + path + "_log");
		setPrimitiveLog(log);
		primitiveStrippedLog = state("betterendforge:" + path + "_stripped_log");
	}

	public IBlockState getPrimitiveStrippedLog() {
		return primitiveStrippedLog;
	}

	private static IBlockState state(String name) {
		Block block = Block.getBlockFromName(name);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find block {}", name);
			return Blocks.AIR.getDefaultState();
		}
		return block.getDefaultState();
	}

	public static boolean isBiome(Biome biome, String... names) {
		if (biome == null) {
			return false;
		}
		ResourceLocation registryName = biome.getRegistryName();
		if (registryName == null) {
			return false;
		}
		for (String name : names) {
			if (name.equals(registryName.toString())) {
				return true;
			}
		}
		return false;
	}

}
