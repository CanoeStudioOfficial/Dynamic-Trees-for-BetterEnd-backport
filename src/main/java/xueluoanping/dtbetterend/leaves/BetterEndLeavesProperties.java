package xueluoanping.dtbetterend.leaves;

import com.canoestudio.retrofuturecore.compat.DynamicTrees;
import com.ferreusveritas.dynamictrees.api.cells.ICellKit;
import com.ferreusveritas.dynamictrees.blocks.LeavesProperties;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

/**
 * Leaves properties with optional Better End "outer leaves" (fur) support.
 * <p>
 * The hydration rule itself lives in RetroFutureCore ({@link DynamicTrees#updateOuterLeaves(World, BlockPos, int)}),
 * which widens the 1.12 hydration property (1..4) to the 1.20 scale (1..7) so the add-on keeps the original
 * thresholds: only the leaves on the outside of the canopy carry outer leaves.
 */
public class BetterEndLeavesProperties extends LeavesProperties {

	private final int lightRequirement;
	private final int smotherLeavesMax;
	private boolean outerLeaves;

	public BetterEndLeavesProperties(ICellKit cellKit, int lightRequirement, int smotherLeavesMax, boolean outerLeaves) {
		super(Blocks.AIR.getDefaultState(), ItemStack.EMPTY, cellKit);
		this.lightRequirement = lightRequirement;
		this.smotherLeavesMax = smotherLeavesMax;
		this.outerLeaves = outerLeaves;
	}

	public void setPrimitiveLeaves(IBlockState state) {
		this.primitiveLeaves = state;
		this.primitiveLeavesItemStack = new ItemStack(net.minecraft.item.Item.getItemFromBlock(state.getBlock()), 1,
			state.getBlock().damageDropped(state));
	}

	@Override
	public int getLightRequirement() {
		return lightRequirement;
	}

	@Override
	public int getSmotherLeavesMax() {
		return smotherLeavesMax;
	}

	@Override
	public boolean updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
		if (outerLeaves) {
			DynamicTrees.updateOuterLeaves(world, pos, smotherLeavesMax);
		}
		return true;
	}

}
