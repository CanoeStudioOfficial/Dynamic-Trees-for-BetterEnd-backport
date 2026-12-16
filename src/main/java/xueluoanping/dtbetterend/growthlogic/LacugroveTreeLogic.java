package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.CoordUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import java.util.Random;

/**
 * Port of the 1.20.1 LacugroveTreeLogic.
 */
public class LacugroveTreeLogic implements IGrowthLogicKit {

	private static final EnumFacing[] HORIZONTALS_AND_DOWN = {
		EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.SOUTH, EnumFacing.NORTH
	};

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[]{0, 2, 0, 0, 0, 0};
		EnumFacing originDir = signal.dir.getOpposite();
		long worldSeed = world.getWorldInfo().getSeed();
		Random random = new Random(CoordUtils.coordHashCode(pos, 3) + worldSeed);
		BlockPos delta = signal.delta;

		if (MathHelper.abs(delta.getX()) > 5 || MathHelper.abs(delta.getZ()) > 5) {
			map[EnumFacing.UP.getIndex()] = 50;
		}

		if (delta.getX() <= 1 && delta.getZ() <= 1) {
			if (delta.getY() > 5 + random.nextInt(4) && delta.getY() % MathHelper.clamp(random.nextInt(3), 1, 3) == 0) {
				map = new int[]{0, 5, random.nextInt(7) + 3, random.nextInt(7) + 3, random.nextInt(7) + 3, random.nextInt(7) + 3};
				for (int i = 2; i < 6; i++) {
					map[EnumFacing.UP.getIndex()] += map[i];
				}
				map[EnumFacing.UP.getIndex()] /= 2;
			}
		}

		if (delta.getX() >= 0 && delta.getZ() > 0) {
			map = new int[]{1, 0, 0, 10, 0, 0};
		} else if (delta.getX() <= 0 && delta.getZ() < 0) {
			map = new int[]{1, 0, 10, 0, 0, 0};
		} else if (delta.getX() < 0 && delta.getZ() >= 0) {
			map = new int[]{1, 0, 0, 0, 10, 0};
		} else if (delta.getX() > 0 && delta.getZ() <= 0) {
			map = new int[]{1, 0, 0, 0, 0, 10};
		}

		if (MathHelper.abs(delta.getX()) > 2 + random.nextInt(2) || MathHelper.abs(delta.getZ()) > 2 + random.nextInt(2)) {
			for (EnumFacing direction : HORIZONTALS_AND_DOWN) {
				if (map[direction.getIndex()] == 0) {
					map[direction.getIndex()] = random.nextInt(5);
				} else {
					map[direction.getIndex()] = random.nextInt(2);
				}
			}
		}

		map[originDir.getIndex()] = 0;
		return map;
	}

	@Override
	public EnumFacing newDirectionSelected(Species species, EnumFacing newDir, GrowSignal signal) {
		boolean inTrunk = signal.delta.getX() == 0 && signal.delta.getZ() == 0;
		if (inTrunk && newDir != EnumFacing.UP) {
			BlockPos pos = signal.rootPos.add(signal.delta);
			Random random = new Random(CoordUtils.coordHashCode(pos, 3));
			BlockPos delta = signal.delta;
			signal.energy /= delta.getY() > 8 + random.nextInt(4) ? 1.5f : 3f;
			float horizontalLimiter = 4f + random.nextInt(3);
			if (signal.energy > horizontalLimiter) {
				signal.energy = horizontalLimiter;
			}
		}
		return newDir;
	}

	@Override
	public float getEnergy(World world, BlockPos pos, Species species, float signalEnergy) {
		long day = world.getTotalWorldTime() / 24000L;
		int month = (int) day / 30;
		return signalEnergy * species.biomeSuitability(world, pos) +
			(CoordUtils.coordHashCode(pos.up(month), 3) % 3);
	}

}
