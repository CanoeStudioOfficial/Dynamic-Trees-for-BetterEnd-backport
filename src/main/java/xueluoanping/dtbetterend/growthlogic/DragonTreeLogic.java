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
 * Port of the 1.20.1 DragonTreeLogic.
 */
public class DragonTreeLogic implements IGrowthLogicKit {

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[]{0, 2, 0, 0, 0, 0};
		BlockPos rootPos = signal.rootPos;
		EnumFacing originDir = signal.dir.getOpposite();
		long worldSeed = world.getWorldInfo().getSeed();
		Random random = new Random(CoordUtils.coordHashCode(pos, 3) + worldSeed);
		BlockPos delta = signal.delta;

		if (MathHelper.abs(delta.getX()) > 5 || MathHelper.abs(delta.getZ()) > 5) {
			map[EnumFacing.UP.getIndex()] = 50;
		}

		random = new Random(CoordUtils.coordHashCode(rootPos, 3) + worldSeed);
		if (delta.getY() > 16 + random.nextInt(4)) {
			map = new int[]{0, 3, random.nextInt(10), random.nextInt(10), random.nextInt(10), random.nextInt(10)};
		}

		random = new Random(CoordUtils.coordHashCode(pos, 3) + worldSeed);
		float ran = random.nextFloat();
		if (MathHelper.abs(delta.getX()) < 5 && MathHelper.abs(delta.getZ()) < 5) {
			if (delta.getX() >= 0 && delta.getZ() > 0) {
				map = new int[]{0, 0, 0, 1, 0, 0};
				if (ran < 0.332f) {
					map = new int[]{0, 10, 0, 1, 0, 0};
				}
			} else if (delta.getX() <= 0 && delta.getZ() < 0) {
				map = new int[]{0, 0, 1, 0, 0, 0};
				if (ran < 0.332f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				}
			} else if (delta.getX() < 0 && delta.getZ() >= 0) {
				map = new int[]{0, 0, 0, 0, 1, 0};
				if (ran < 0.332f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				}
			} else if (delta.getX() > 0 && delta.getZ() <= 0) {
				map = new int[]{0, 0, 0, 0, 0, 1};
				if (ran < 0.332f) {
					map = new int[]{0, 10, 0, 0, 0, 0};
				}
			}

			if (MathHelper.abs(delta.getX()) < 3 && MathHelper.abs(delta.getZ()) < 3 && ran > 0.85f) {
				map[EnumFacing.UP.getIndex()] += 1;
			}
		}

		map[originDir.getIndex()] = 0;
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
