/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.endmod.EndModMod;

public class EndModModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, EndModMod.MODID);
	public static final DeferredHolder<Potion, Potion> BOTTLE_OF_GOOP = REGISTRY.register("bottle_of_goop", () -> new Potion(new MobEffectInstance(EndModModMobEffects.GOOPED, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HYDROPHOBIA = REGISTRY.register("hydrophobia", () -> new Potion(new MobEffectInstance(EndModModMobEffects.HYDROPHOBIC, 3600, 0, false, true)));
}