package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.IPostGrowFeature;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.CoordUtils;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import mod.beethoven92.betterendforge.common.block.BlockProperties;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;
import java.util.Random;

/**
 * Hangs Better End flowers (filalux / tenanea flowers) below the branches of a generated tree.
 * Port of the 1.20.1 mod's FlowerVinesGenFeature.
 */
public class FeatureGenFlowerVines implements IPostGenFeature, IPostGrowFeature {

	private final String blockName;

	public FeatureGenFlowerVines(String blockName) {
		this.blockName = blockName;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		if (safeBounds == SafeChunkBounds.ANY || endPoints.isEmpty()) {
			return false;
		}
		Block block = Block.getBlockFromName(blockName);
		if (block == null) {
			return false;
		}

		Random rand = world.rand;
		for (int i = 0; i < 4; i++) {
			BlockPos branchPos = endPoints.get(rand.nextInt(endPoints.size()));
			addVine(world, species, rootPos, branchPos, block, safeBounds, rand);
		}
		return true;
	}

	@Override
	public boolean postGrow(World world, BlockPos rootPos, BlockPos treePos, Species species, int soilLife, boolean natural) {
		if (natural) {
			Block block = Block.getBlockFromName(blockName);
			if (block != null) {
				addVine(world, species, rootPos, treePos, block, SafeChunkBounds.ANY, world.rand);
			}
		}
		return false;
	}

	private void addVine(World world, Species species, BlockPos rootPos, BlockPos branchPos, Block block, SafeChunkBounds safeBounds, Random rand) {
		BlockPos pos = CoordUtils.getRayTraceFruitPos(world, species, rootPos, branchPos, safeBounds);
		if (pos == BlockPos.ORIGIN) {
			return;
		}

		int maxLength = 2 + rand.nextInt(5);
		for (int i = 0; i < maxLength; i++) {
			BlockPos vinePos = pos.down(i);
			if (!world.isAirBlock(vinePos)) {
				break;
			}
			if (safeBounds != SafeChunkBounds.ANY && !safeBounds.inBounds(vinePos, true)) {
				break;
			}
			IBlockState state = block.getDefaultState();
			if (i == 0) {
				state = state.withProperty(BlockProperties.TRIPLE_SHAPE, BlockProperties.TripleShape.TOP);
			} else if (i == maxLength - 1 || !world.isAirBlock(vinePos.down())) {
				state = state.withProperty(BlockProperties.TRIPLE_SHAPE, BlockProperties.TripleShape.BOTTOM);
			} else {
				state = state.withProperty(BlockProperties.TRIPLE_SHAPE, BlockProperties.TripleShape.MIDDLE);
			}
			world.setBlockState(vinePos, state, 2);
		}
	}

}
