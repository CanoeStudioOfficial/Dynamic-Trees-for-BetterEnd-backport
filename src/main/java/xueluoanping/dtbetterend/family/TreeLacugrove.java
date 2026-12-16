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

public class TreeLacugrove extends BetterEndTreeFamily {

	public TreeLacugrove() {
		super("lacugrove");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesLacugrove(this));
	}

	public static class SpeciesLacugrove extends Species {

		SpeciesLacugrove(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("lacugrove"), treeFamily);

			setBasicGrowingParameters(0.8f, 80.0f, 4, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.LACUGROVE);
			setSoilLongevity(40);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.MOSS_OR_DUST);

			addGenFeature(new FeatureGenRoots(5));
			addGenFeature(new FeatureGenMound(5));
			addGenFeature(new FeatureGenClearVolume(6));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":lacugrove_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:megalake_grove");
		}

	}

}
