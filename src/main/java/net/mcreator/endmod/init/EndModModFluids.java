/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.endmod.fluid.GoopFluid;
import net.mcreator.endmod.EndModMod;

public class EndModModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, EndModMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> GOOP = REGISTRY.register("goop", () -> new GoopFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_GOOP = REGISTRY.register("flowing_goop", () -> new GoopFluid.Flowing());

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(GOOP.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_GOOP.get(), RenderType.translucent());
		}
	}
}