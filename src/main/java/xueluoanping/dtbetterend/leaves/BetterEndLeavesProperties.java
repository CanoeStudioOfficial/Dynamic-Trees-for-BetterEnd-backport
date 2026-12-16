package xueluoanping.dtbetterend.leaves;

import com.ferreusveritas.dynamictrees.api.cells.ICellKit;
import com.ferreusveritas.dynamictrees.blocks.BlockDynamicLeaves;
import com.ferreusveritas.dynamictrees.blocks.LeavesProperties;
import mod.beethoven92.betterendforge.common.block.template.FurBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

/**
 * Leaves properties with optional Better End "outer leaves" (fur) support.
 * <p>
 * Dynamic Trees 1.12 only knows 4 hydration levels (1..4), so the 1.20 "grow fur on old leaves / drop it with the
 * leaves" behaviour is mapped onto them: fur only grows on low hydration (outer) leaves and is removed together with
 * a leaf that is about to decay.
 */
public class BetterEndLeavesProperties extends LeavesProperties {

	private final int lightRequirement;
	private final int smotherLeavesMax;
	private Block outerBlock;

	public BetterEndLeavesProperties(ICellKit cellKit, int lightRequirement, int smotherLeavesMax, Block outerBlock) {
		super(Blocks.AIR.getDefaultState(), ItemStack.EMPTY, cellKit);
		this.lightRequirement = lightRequirement;
		this.smotherLeavesMax = smotherLeavesMax;
		this.outerBlock = outerBlock;
	}

	public void setPrimitiveLeaves(IBlockState state) {
		this.primitiveLeaves = state;
		this.primitiveLeavesItemStack = new ItemStack(net.minecraft.item.Item.getItemFromBlock(state.getBlock()), 1,
			state.getBlock().damageDropped(state));
	}

	public void setOuterBlock(Block outerBlock) {
		this.outerBlock = outerBlock;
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
		if (outerBlock == null || !(state.getBlock() instanceof BlockDynamicLeaves)) {
			return true;
		}

		int hydro = state.getValue(BlockDynamicLeaves.HYDRO);

		// A leaf that is about to decay takes its fur with it.
		if (hydro <= 1) {
			for (EnumFacing dir : EnumFacing.values()) {
				BlockPos offsetPos = pos.offset(dir);
				if (world.getBlockState(offsetPos).getBlock() == outerBlock) {
					world.setBlockToAir(offsetPos);
				}
			}
			return true;
		}

		Block.EnumBlockRenderType unused;
		if (hydro > 2) {
			return true;
		}

		if (rand.nextFloat() > 0.95f) {
			for (EnumFacing dir : EnumFacing.values()) {
				if (dir == EnumFacing.DOWN) {
					continue;
				}
				BlockPos offsetPos = pos.offset(dir);
				if (world.isAirBlock(offsetPos)) {
					world.setBlockState(offsetPos, outerBlock.getDefaultState().withProperty(FurBlock.FACING, dir), 3);
				}
			}
		}
		return true;
	}

}
