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

public class TreeDragonTree extends BetterEndTreeFamily {

	public TreeDragonTree() {
		super("dragon_tree");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesDragonTree(this));
	}

	public static class SpeciesDragonTree extends Species {

		SpeciesDragonTree(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("dragon_tree"), treeFamily);

			setBasicGrowingParameters(0.8f, 80.0f, 2, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.DRAGON_TREE);
			setSoilLongevity(20);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.SHADOW_GRASS);

			addGenFeature(new FeatureGenRoots(8));
			addGenFeature(new FeatureGenMound(5));
			addGenFeature(new FeatureGenClearVolume(6));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":dragon_tree_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:shadow_forest");
		}

	}

}
