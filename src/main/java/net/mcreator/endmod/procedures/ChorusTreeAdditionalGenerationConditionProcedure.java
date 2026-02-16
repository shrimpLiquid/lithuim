package net.mcreator.endmod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.endmod.init.EndModModBlocks;

public class ChorusTreeAdditionalGenerationConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if (EndModModBlocks.CHORUS_GRASS.get() == (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock()) {
			return true;
		}
		return false;
	}
}