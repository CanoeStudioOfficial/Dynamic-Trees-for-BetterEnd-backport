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
 * Port of the 1.20.1 LucerniaTreeLogic.
 */
public class LucerniaTreeLogic implements IGrowthLogicKit {

	private static final EnumFacing[] HORIZONTALS = {
		EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH
	};

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[]{0, 2, 0, 0, 0, 0};
		long worldSeed = world.getWorldInfo().getSeed();
		Random random = new Random(CoordUtils.coordHashCode(pos, 3) + worldSeed);
		BlockPos delta = signal.delta;

		if (signal.numSteps == 5 + random.nextInt(2)) {
			map = new int[]{0, 3, 1 + random.nextInt(2), 1 + random.nextInt(2), 1 + random.nextInt(2), 1 + random.nextInt(2)};
		} else {
			float ran = random.nextFloat();
			if (delta.getX() >= 0 && delta.getZ() > 0) {
				map = new int[]{0, 0, 0, 10, 0, 0};
				if (ran < 0.456f) {
					map = new int[]{0, 10, 0, 1, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 1, 0, 10};
				}
			} else if (delta.getX() <= 0 && delta.getZ() < 0) {
				map = new int[]{0, 0, 10, 0, 0, 0};
				if (ran < 0.456f) {
					map = new int[]{0, 10, 1, 0, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 1, 10, 0};
				}
			} else if (delta.getX() < 0 && delta.getZ() >= 0) {
				map = new int[]{0, 0, 0, 0, 10, 0};
				if (ran < 0.456f) {
					map = new int[]{0, 10, 0, 0, 1, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 10, 1, 0};
				}
			} else if (delta.getX() > 0 && delta.getZ() <= 0) {
				map = new int[]{0, 0, 0, 0, 0, 10};
				if (ran < 0.456f) {
					map = new int[]{0, 10, 0, 0, 0, 1};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 10, 0, 0, 1};
				}
			} else {
				map[EnumFacing.UP.getIndex()] = 1;
				map[2 + random.nextInt(4)] = 4;
				map = new int[]{0, 3, 1 + random.nextInt(2), 1 + random.nextInt(2), 1 + random.nextInt(2), 1 + random.nextInt(2)};
			}

			if (MathHelper.abs(delta.getX()) > 9 || MathHelper.abs(delta.getZ()) > 9) {
				map[EnumFacing.UP.getIndex()] = 20;
			}

			if (delta.getY() > 15 + random.nextInt(7)) {
				map = new int[]{0, 0, random.nextInt(4), random.nextInt(4), random.nextInt(4), random.nextInt(4)};
			}

			if (delta.getY() > 8 + random.nextInt(4)) {
				for (EnumFacing direction : HORIZONTALS) {
					map[direction.getIndex()] = random.nextInt(2);
				}
			}
		}

		map[signal.dir.getOpposite().getIndex()] = 0;
		return map;
	}

	@Override
	public EnumFacing newDirectionSelected(Species species, EnumFacing newDir, GrowSignal signal) {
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
