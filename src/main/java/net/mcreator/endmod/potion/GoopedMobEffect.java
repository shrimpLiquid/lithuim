package net.mcreator.endmod.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.endmod.procedures.GoopedActiveTickConditionProcedure;

public class GoopedMobEffect extends MobEffect {
	public GoopedMobEffect() {
		super(MobEffectCategory.NEUTRAL, -4501778);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		GoopedActiveTickConditionProcedure.execute(entity.level(), entity);
		return super.applyEffectTick(entity, amplifier);
	}
}