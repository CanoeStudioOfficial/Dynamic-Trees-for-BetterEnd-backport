package xueluoanping.dtbetterend;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Outer leaves (fur) must never drop items, matching the 1.20.1 mod which clears their drops via a mixin.
 */
public class ModEvents {

	private static Block lucerniaOuterLeaves;
	private static Block tenaneaOuterLeaves;

	public static void register() {
		lucerniaOuterLeaves = Block.getBlockFromName("betterendforge:lucernia_outer_leaves");
		tenaneaOuterLeaves = Block.getBlockFromName("betterendforge:tenanea_outer_leaves");
		net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new ModEvents());
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public void onHarvestDrops(BlockEvent.HarvestDropsEvent event) {
		IBlockState state = event.getState();
		Block block = state.getBlock();
		if (block == lucerniaOuterLeaves || block == tenaneaOuterLeaves) {
			event.getDrops().clear();
		}
	}

}
