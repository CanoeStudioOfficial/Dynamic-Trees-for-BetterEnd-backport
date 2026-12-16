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
import xueluoanping.dtbetterend.featuregen.FeatureGenFlowerVines;

public class TreeTenanea extends BetterEndTreeFamily {

	public TreeTenanea() {
		super("tenanea");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesTenanea(this));
	}

	public static class SpeciesTenanea extends Species {

		SpeciesTenanea(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("tenanea"), treeFamily);

			setBasicGrowingParameters(0.5f, 36.0f, 1, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.TENANEA);
			setSoilLongevity(20);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.PINK_MOSS);

			addGenFeature(new FeatureGenRoots(8));
			addGenFeature(new FeatureGenMound(5));
			addGenFeature(new FeatureGenClearVolume(6));
			addGenFeature(new FeatureGenFlowerVines("betterendforge:tenanea_flowers"));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":tenanea_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:blossoming_spires");
		}

	}

}
