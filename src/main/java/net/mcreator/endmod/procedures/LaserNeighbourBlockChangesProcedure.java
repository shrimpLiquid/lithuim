package net.mcreator.endmod.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.endmod.init.EndModModBlocks;

public class LaserNeighbourBlockChangesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (!(EndModModBlocks.LASER
				.get() == (world.getBlockState(BlockPos.containing(x - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
						z - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()))).getBlock()
				|| EndModModBlocks.LASER_EMITER.get() == (world.getBlockState(BlockPos.containing(x - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
						z - (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()))).getBlock())) {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		}
		if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
				z + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()))).getBlock()) {
			if (255 > (blockstate.getBlock().getStateDefinition().getProperty("length") instanceof IntegerProperty _getip26 ? blockstate.getValue(_getip26) : -1)) {
				world.setBlock(
						BlockPos.containing(x + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepX(), y + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepY(),
								z + (getBlockDirection(world, BlockPos.containing(x, y, z))).getStepZ()),
						(blockStateWithInt((blockStateWithDirection(EndModModBlocks.LASER.get().defaultBlockState(), (getBlockDirection(world, BlockPos.containing(x, y, z))))), "length",
								1 + (blockstate.getBlock().getStateDefinition().getProperty("length") instanceof IntegerProperty _getip36 ? blockstate.getValue(_getip36) : -1))),
						3);
			}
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

	private static BlockState blockStateWithDirection(BlockState blockState, Direction newValue) {
		Property<?> prop = blockState.getBlock().getStateDefinition().getProperty("facing");
		if (prop instanceof DirectionProperty dp && dp.getPossibleValues().contains(newValue))
			return blockState.setValue(dp, newValue);
		prop = blockState.getBlock().getStateDefinition().getProperty("axis");
		return prop instanceof EnumProperty ep && ep.getPossibleValues().contains(newValue.getAxis()) ? blockState.setValue(ep, newValue.getAxis()) : blockState;
	}

	private static BlockState blockStateWithInt(BlockState blockState, String property, int newValue) {
		Property<?> prop = blockState.getBlock().getStateDefinition().getProperty(property);
		return prop instanceof IntegerProperty ip && prop.getPossibleValues().contains(newValue) ? blockState.setValue(ip, newValue) : blockState;
	}
}