package net.mcreator.endmod.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.endmod.init.EndModModBlocks;

public class LaserEmiterRedstoneOffProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (EndModModBlocks.LASER.get() == (world.getBlockState(BlockPos.containing(x + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
				z + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()))).getBlock()) {
			world.setBlock(BlockPos.containing(x + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
					z + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()), Blocks.AIR.defaultBlockState(), 3);
		}
		{
			int _value = 0;
			BlockPos _pos = BlockPos.containing(x, y, z);
			BlockState _bs = world.getBlockState(_pos);
			if (_bs.getBlock().getStateDefinition().getProperty("blockstate") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
				world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
		}
	}

	private static Direction getBlockDirection(LevelAccessor world, BlockPos pos) {
		BlockState blockState = world.getBlockState(pos);
		Property<?> property = blockState.getBlock().getStateDefinition().getProperty("facing");
		if (property != null && blockState.getValue(property) instanceof Direction direction)
			return direction;
		else if (blockState.hasProperty(BlockStateProperties.AXIS))
			return Direction.fromAxisAndDirection(blockState.getValue(BlockStateProperties.AXIS), Direction.AxisDirection.POSITIVE);
		else if (blockState.hasProperty(BlockStateProperties.HORIZONTAL_AXIS))
			return Direction.fromAxisAndDirection(blockState.getValue(BlockStateProperties.HORIZONTAL_AXIS), Direction.AxisDirection.POSITIVE);
		return Direction.NORTH;
	}
}