/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.endmod.potion.HydrophobicMobEffect;
import net.mcreator.endmod.potion.GoopedMobEffect;
import net.mcreator.endmod.EndModMod;

public class EndModModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, EndModMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> GOOPED = REGISTRY.register("gooped", () -> new GoopedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> HYDROPHOBIC = REGISTRY.register("hydrophobic", () -> new HydrophobicMobEffect());
}