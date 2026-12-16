package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.api.TreeRegistry;
import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import xueluoanping.dtbetterend.growthlogic.DragonTreeLogic;
import xueluoanping.dtbetterend.growthlogic.LacugroveTreeLogic;
import xueluoanping.dtbetterend.growthlogic.LucerniaTreeLogic;
import xueluoanping.dtbetterend.growthlogic.PythadendronTreeLogic;
import xueluoanping.dtbetterend.growthlogic.TenaneaTreeLogic;

public class ModGrowthLogic {

	public static final IGrowthLogicKit DRAGON_TREE = new DragonTreeLogic();
	public static final IGrowthLogicKit LACUGROVE = new LacugroveTreeLogic();
	public static final IGrowthLogicKit LUCERNIA = new LucerniaTreeLogic();
	public static final IGrowthLogicKit PYTHADENDRON = new PythadendronTreeLogic();
	public static final IGrowthLogicKit TENANEA = new TenaneaTreeLogic();

	public static void register() {
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("dragon_tree"), DRAGON_TREE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("lacugrove"), LACUGROVE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("lucernia"), LUCERNIA);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("pythadendron"), PYTHADENDRON);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("tenanea"), TENANEA);
	}

}
