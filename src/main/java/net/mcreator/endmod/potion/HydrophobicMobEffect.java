package net.mcreator.endmod.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.endmod.procedures.HydrophobicOnEffectActiveTickProcedure;

public class HydrophobicMobEffect extends MobEffect {
	public HydrophobicMobEffect() {
		super(MobEffectCategory.HARMFUL, -3428140);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		HydrophobicOnEffectActiveTickProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(entity, amplifier);
	}
}