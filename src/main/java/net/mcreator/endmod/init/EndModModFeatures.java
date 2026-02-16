/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.core.registries.Registries;

import net.mcreator.endmod.world.features.SmallCrystalsFeature;
import net.mcreator.endmod.world.features.CrystalgenFeature;
import net.mcreator.endmod.world.features.ChorusTreeFeature;
import net.mcreator.endmod.EndModMod;

public class EndModModFeatures {
	public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(Registries.FEATURE, EndModMod.MODID);
	public static final DeferredHolder<Feature<?>, Feature<?>> CHORUS_TREE = REGISTRY.register("chorus_tree", ChorusTreeFeature::new);
	public static final DeferredHolder<Feature<?>, Feature<?>> CRYSTALGEN = REGISTRY.register("crystalgen", CrystalgenFeature::new);
	public static final DeferredHolder<Feature<?>, Feature<?>> SMALL_CRYSTALS = REGISTRY.register("small_crystals", SmallCrystalsFeature::new);
}