package net.mcreator.endmod.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.endmod.init.EndModModItems;
import net.mcreator.endmod.init.EndModModFluids;
import net.mcreator.endmod.init.EndModModFluidTypes;
import net.mcreator.endmod.init.EndModModBlocks;

public abstract class GoopFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> EndModModFluidTypes.GOOP_TYPE.get(), () -> EndModModFluids.GOOP.get(), () -> EndModModFluids.FLOWING_GOOP.get()).explosionResistance(100f)
			.tickRate(30).bucket(() -> EndModModItems.GOOP_BUCKET.get()).block(() -> (LiquidBlock) EndModModBlocks.GOOP.get());

	private GoopFluid() {
		super(PROPERTIES);
	}

	public static class Source extends GoopFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends GoopFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}