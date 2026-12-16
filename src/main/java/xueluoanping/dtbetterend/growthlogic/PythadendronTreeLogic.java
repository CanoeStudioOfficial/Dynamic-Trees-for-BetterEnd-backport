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
 * Port of the 1.20.1 PythadendronTreeLogic.
 */
public class PythadendronTreeLogic implements IGrowthLogicKit {

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[]{0, 10, 0, 0, 0, 0};
		BlockPos rootPos = signal.rootPos;
		long worldSeed = world.getWorldInfo().getSeed();
		Random random = new Random(CoordUtils.coordHashCode(pos, 3) + worldSeed);
		BlockPos delta = signal.delta;

		if (signal.numSteps == 10 + random.nextInt(2)) {
			map = new int[]{0, 0, random.nextInt(2), random.nextInt(2), random.nextInt(2), random.nextInt(2)};
		} else if (signal.numSteps == 15 + random.nextInt(2)) {
			map = new int[]{0, 0, random.nextInt(2), random.nextInt(2), random.nextInt(2), random.nextInt(2)};
		} else {
			float ran = random.nextFloat();
			if (delta.getX() >= 0 && delta.getZ() > 0) {
				map = new int[]{0, 0, 0, 10, 0, 0};
				if (ran < 0.5f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 0, 0, 10};
				}
			} else if (delta.getX() <= 0 && delta.getZ() < 0) {
				map = new int[]{0, 0, 10, 0, 0, 0};
				if (ran < 0.5f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 0, 10, 0};
				}
			} else if (delta.getX() < 0 && delta.getZ() >= 0) {
				map = new int[]{0, 0, 0, 0, 10, 0};
				if (ran < 0.5f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 0, 10, 0, 0};
				}
			} else if (delta.getX() > 0 && delta.getZ() <= 0) {
				map = new int[]{0, 0, 0, 0, 0, 10};
				if (ran < 0.5f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				} else if (ran < 0.66f) {
					map = new int[]{0, 0, 10, 0, 0, 0};
				}
			}

			if (MathHelper.abs(delta.getX()) > 5 || MathHelper.abs(delta.getZ()) > 5) {
				map[EnumFacing.UP.getIndex()] = 50;
			}

			random = new Random(CoordUtils.coordHashCode(rootPos, 3) + worldSeed);
			if (delta.getY() > 21 + random.nextInt(4)) {
				map = new int[]{0, 0, random.nextInt(10), random.nextInt(10), random.nextInt(10), random.nextInt(10)};
			}
			if (16 + random.nextInt(2) < delta.getY() && delta.getY() < 18 + random.nextInt(2)) {
				map = new int[]{0, 10, random.nextInt(10), random.nextInt(10), random.nextInt(10), random.nextInt(10)};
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
