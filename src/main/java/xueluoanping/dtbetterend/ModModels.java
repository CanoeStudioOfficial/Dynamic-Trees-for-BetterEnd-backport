package xueluoanping.dtbetterend;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(modid = DTBetterEnd.MODID)
public class ModModels {

	@SubscribeEvent
	@SideOnly(Side.CLIENT)
	public static void register(ModelRegistryEvent event) {
		// 必须在模型加载前解析原版树叶，否则动态树叶的 state mapper 会拿到空气方块而映射到缺失模型
		ModTrees.resolvePrimitives();
		ModLeavesProperties.resolvePrimitives();
		DTBetterEnd.proxy.registerModels();
	}

}
