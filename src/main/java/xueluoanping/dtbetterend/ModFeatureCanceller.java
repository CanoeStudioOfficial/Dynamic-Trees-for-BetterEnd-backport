package xueluoanping.dtbetterend;

import mod.beethoven92.betterendforge.common.init.ModConfiguredFeatures;
import mod.beethoven92.betterendforge.common.world.moderngen.decorator.ConfiguredFeature;
import mod.beethoven92.betterendforge.common.world.moderngen.decorator.EndDecorator;
import net.minecraft.world.biome.Biome;

import java.util.Arrays;
import java.util.List;

/**
 * Removes the Better End tree features from the biomes handled by Dynamic Trees so that only the
 * dynamic versions generate. This mirrors the 1.20.1 addon's feature_cancellers.json.
 */
public class ModFeatureCanceller {

	public static void cancel() {
		List<ConfiguredFeature<?, ?>> trees = Arrays.asList(
			ModConfiguredFeatures.DRAGON_TREE,
			ModConfiguredFeatures.LACUGROVE,
			ModConfiguredFeatures.LUCERNIA,
			ModConfiguredFeatures.PYTHADENDRON,
			ModConfiguredFeatures.TENANEA,
			ModConfiguredFeatures.TENANEA_BUSH
		);

		for (Biome biome : Biome.REGISTRY) {
			if (biome != null && biome.decorator instanceof EndDecorator) {
				EndDecorator decorator = (EndDecorator) biome.decorator;
				for (List<ConfiguredFeature<?, ?>> stage : decorator.list) {
					stage.removeAll(trees);
				}
			}
		}
	}

}
