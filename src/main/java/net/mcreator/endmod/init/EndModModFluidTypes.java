/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.endmod.fluid.types.GoopFluidType;
import net.mcreator.endmod.EndModMod;

public class EndModModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, EndModMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> GOOP_TYPE = REGISTRY.register("goop", () -> new GoopFluidType());
}