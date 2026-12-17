package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.api.client.ModelHelper;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.blocks.BlockDynamicLeaves;
import com.ferreusveritas.dynamictrees.blocks.BlockSurfaceRoot;
import com.ferreusveritas.dynamictrees.blocks.LeavesPaging;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends ProxyCommon {

	@Override
	public void init(FMLInitializationEvent event) {
		LeavesPaging.getLeavesMapForModId(DTBetterEnd.MODID).values().forEach(leaves ->
			ModelHelper.regColorHandler(leaves, (state, world, pos, tintIndex) ->
				((BlockDynamicLeaves) state.getBlock()).getProperties(state).foliageColorMultiplier(state, world, pos)
			)
		);
		// TEMP DEBUG
		net.minecraft.client.renderer.BlockModelShapes shapes = com.ferreusveritas.dynamictrees.client.QuadManipulator.getModelManager().getBlockModelShapes();
		for (BlockDynamicLeaves leaves : LeavesPaging.getLeavesMapForModId(DTBetterEnd.MODID).values()) {
			for (net.minecraft.block.state.IBlockState state : leaves.getBlockState().getValidStates()) {
				Object props = leaves.getProperties(state);
				Object prim = leaves.getProperties(state).getPrimitiveLeaves();
				DTBetterEnd.LOGGER.info("LEAVES DEBUG state={} props={} prim={} model={} missing={}",
					state, props, prim,
					com.ferreusveritas.dynamictrees.client.QuadManipulator.getModelLocation((net.minecraft.block.state.IBlockState) prim),
					shapes.getModelForState(state) == shapes.getModelManager().getMissingModel());
			}
		}
	}

	@Override
	public void registerModels() {
		for (TreeFamily family : ModTrees.families) {
			BlockBranch branch = family.getDynamicBranch();
			ModelHelper.regModel(branch);

			ModelResourceLocation branchModel = new ModelResourceLocation(branch.getRegistryName(), "normal");
			ModelHelper.setGenericStateMapper(branch, branchModel);
			if (branch instanceof BlockBranchThick) {
				ModelHelper.setGenericStateMapper(((BlockBranchThick) branch).otherBlock, branchModel);
			}

			BlockSurfaceRoot roots = family.getSurfaceRoots();
			if (roots != null) {
				ModelLoader.setCustomStateMapper(roots, new StateMap.Builder().ignore(roots.getIgnorableProperties()).build());
			}

			ModelHelper.regModel(family.getCommonSpecies().getSeed());
		}
	}

}
