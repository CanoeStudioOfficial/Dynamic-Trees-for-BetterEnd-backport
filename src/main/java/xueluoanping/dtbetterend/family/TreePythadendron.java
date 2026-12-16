package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenClearVolume;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenMound;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenRoots;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;

public class TreePythadendron extends BetterEndTreeFamily {

	public TreePythadendron() {
		super("pythadendron");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesPythadendron(this));
	}

	public static class SpeciesPythadendron extends Species {

		SpeciesPythadendron(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("pythadendron"), treeFamily);

			setBasicGrowingParameters(0.8f, 64.0f, 2, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.PYTHADENDRON);
			setSoilLongevity(20);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.CHORUS_NYLIUM);

			addGenFeature(new FeatureGenRoots(8));
			addGenFeature(new FeatureGenMound(5));
			addGenFeature(new FeatureGenClearVolume(6));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":pythadendron_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:chorus_forest");
		}

	}

}
