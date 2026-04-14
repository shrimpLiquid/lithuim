/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.endmod.block.*;
import net.mcreator.endmod.EndModMod;

public class EndModModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(EndModMod.MODID);
	public static final DeferredBlock<Block> CHORUS_WOOD;
	public static final DeferredBlock<Block> CHORUS_LOG;
	public static final DeferredBlock<Block> CHORUS_PLANKS;
	public static final DeferredBlock<Block> CHORUS_LEAVES;
	public static final DeferredBlock<Block> CHORUS_STAIRS;
	public static final DeferredBlock<Block> CHORUS_SLAB;
	public static final DeferredBlock<Block> CHORUS_FENCE;
	public static final DeferredBlock<Block> CHORUS_FENCE_GATE;
	public static final DeferredBlock<Block> CHORUS_PRESSURE_PLATE;
	public static final DeferredBlock<Block> CHORUS_BUTTON;
	public static final DeferredBlock<Block> STRIPPED_CHORUS_LOG;
	public static final DeferredBlock<Block> STRIPPED_CHORUS_WOOD;
	public static final DeferredBlock<Block> CHORUS_DOOR;
	public static final DeferredBlock<Block> CHORUS_TRAPDOOR;
	public static final DeferredBlock<Block> CHORUS_GRASS_PLANT;
	public static final DeferredBlock<Block> CHORUS_GRASS;
	public static final DeferredBlock<Block> CHORUS_DAISY;
	public static final DeferredBlock<Block> CHORUS_SAPPLING;
	public static final DeferredBlock<Block> CERAVONIC_CRYSTAL_BLOCK;
	public static final DeferredBlock<Block> ZOLTIC_CRYSTAL_BLOCK;
	public static final DeferredBlock<Block> ZEILONIC_CRYSTAL_BLOCK;
	public static final DeferredBlock<Block> FIOLIC_CRYSTAL_BLOCK;
	public static final DeferredBlock<Block> CERAVONIC_CRYSTAL;
	public static final DeferredBlock<Block> ZOLTIC_CRYSTAL;
	public static final DeferredBlock<Block> ZIELONIC_CRYSTAL;
	public static final DeferredBlock<Block> FIOLIC_CRYSTAL;
	public static final DeferredBlock<Block> CERAVONIC_CRYSTAL_BRICKS;
	public static final DeferredBlock<Block> ZOLTIC_CRYSTAL_BRICKS;
	public static final DeferredBlock<Block> ZEILONIC_CRYSTAL_BRICKS;
	public static final DeferredBlock<Block> FIOLIC_CRYSTAL_BRICKS;
	public static final DeferredBlock<Block> CERAVONIC_CRYSTAL_STAIRS;
	public static final DeferredBlock<Block> ZOLTIC_CRYSTAL_STAIRS;
	public static final DeferredBlock<Block> ZEILONIC_CRYSTAL_STAIRS;
	public static final DeferredBlock<Block> FIOLIC_CRYSTAL_STAIRS;
	public static final DeferredBlock<Block> LITHUIMBLOCK;
	public static final DeferredBlock<Block> LITHUIM_ORE;
	public static final DeferredBlock<Block> OBSIDIAN_LITHUIM_ORE;
	public static final DeferredBlock<Block> CERAVONIC_CRYSTAL_BRICKS_SLAB;
	public static final DeferredBlock<Block> ZOLTIC_CRYSTAL_BRICKS_SLAB;
	public static final DeferredBlock<Block> ZEILONIC_CRYSTAL_BRICK_SLAB;
	public static final DeferredBlock<Block> FIOLIC_CRYSTAL_BRICK_SLAB;
	public static final DeferredBlock<Block> LASER;
	public static final DeferredBlock<Block> LASER_EMITER;
	public static final DeferredBlock<Block> LASER_DETECTOR;
	public static final DeferredBlock<Block> YTTRIUM_ORE;
	public static final DeferredBlock<Block> YTTRIUM_SAND_COMPOSITE;
	public static final DeferredBlock<Block> YTRRIUM_GLASS;
	public static final DeferredBlock<Block> CHORUS_BLOOM;
	public static final DeferredBlock<Block> GOOP;
	static {
		CHORUS_WOOD = REGISTRY.register("chorus_wood", ChorusWoodBlock::new);
		CHORUS_LOG = REGISTRY.register("chorus_log", ChorusLogBlock::new);
		CHORUS_PLANKS = REGISTRY.register("chorus_planks", ChorusPlanksBlock::new);
		CHORUS_LEAVES = REGISTRY.register("chorus_leaves", ChorusLeavesBlock::new);
		CHORUS_STAIRS = REGISTRY.register("chorus_stairs", ChorusStairsBlock::new);
		CHORUS_SLAB = REGISTRY.register("chorus_slab", ChorusSlabBlock::new);
		CHORUS_FENCE = REGISTRY.register("chorus_fence", ChorusFenceBlock::new);
		CHORUS_FENCE_GATE = REGISTRY.register("chorus_fence_gate", ChorusFenceGateBlock::new);
		CHORUS_PRESSURE_PLATE = REGISTRY.register("chorus_pressure_plate", ChorusPressurePlateBlock::new);
		CHORUS_BUTTON = REGISTRY.register("chorus_button", ChorusButtonBlock::new);
		STRIPPED_CHORUS_LOG = REGISTRY.register("stripped_chorus_log", StrippedChorusLogBlock::new);
		STRIPPED_CHORUS_WOOD = REGISTRY.register("stripped_chorus_wood", StrippedChorusWoodBlock::new);
		CHORUS_DOOR = REGISTRY.register("chorus_door", ChorusDoorBlock::new);
		CHORUS_TRAPDOOR = REGISTRY.register("chorus_trapdoor", ChorusTrapdoorBlock::new);
		CHORUS_GRASS_PLANT = REGISTRY.register("chorus_grass_plant", ChorusGrassPlantBlock::new);
		CHORUS_GRASS = REGISTRY.register("chorus_grass", ChorusGrassBlock::new);
		CHORUS_DAISY = REGISTRY.register("chorus_daisy", ChorusDaisyBlock::new);
		CHORUS_SAPPLING = REGISTRY.register("chorus_sappling", ChorusSapplingBlock::new);
		CERAVONIC_CRYSTAL_BLOCK = REGISTRY.register("ceravonic_crystal_block", CeravonicCrystalBlockBlock::new);
		ZOLTIC_CRYSTAL_BLOCK = REGISTRY.register("zoltic_crystal_block", ZolticCrystalBlockBlock::new);
		ZEILONIC_CRYSTAL_BLOCK = REGISTRY.register("zeilonic_crystal_block", ZeilonicCrystalBlockBlock::new);
		FIOLIC_CRYSTAL_BLOCK = REGISTRY.register("fiolic_crystal_block", FiolicCrystalBlockBlock::new);
		CERAVONIC_CRYSTAL = REGISTRY.register("ceravonic_crystal", CeravonicBlock::new);
		ZOLTIC_CRYSTAL = REGISTRY.register("zoltic_crystal", ZolticCrystalBlock::new);
		ZIELONIC_CRYSTAL = REGISTRY.register("zielonic_crystal", ZielonicCrystalBlock::new);
		FIOLIC_CRYSTAL = REGISTRY.register("fiolic_crystal", FiolicCrystalBlock::new);
		CERAVONIC_CRYSTAL_BRICKS = REGISTRY.register("ceravonic_crystal_bricks", CeravonicCrystalBricksBlock::new);
		ZOLTIC_CRYSTAL_BRICKS = REGISTRY.register("zoltic_crystal_bricks", ZolticCrystalBricksBlock::new);
		ZEILONIC_CRYSTAL_BRICKS = REGISTRY.register("zeilonic_crystal_bricks", ZeilonicCrystalBricksBlock::new);
		FIOLIC_CRYSTAL_BRICKS = REGISTRY.register("fiolic_crystal_bricks", FiolicCrystalBricksBlock::new);
		CERAVONIC_CRYSTAL_STAIRS = REGISTRY.register("ceravonic_crystal_stairs", CeravonicCrystalStairsBlock::new);
		ZOLTIC_CRYSTAL_STAIRS = REGISTRY.register("zoltic_crystal_stairs", ZolticCrystalStairsBlock::new);
		ZEILONIC_CRYSTAL_STAIRS = REGISTRY.register("zeilonic_crystal_stairs", ZeilonicCrystalStairsBlock::new);
		FIOLIC_CRYSTAL_STAIRS = REGISTRY.register("fiolic_crystal_stairs", FiolicCrystalStairsBlock::new);
		LITHUIMBLOCK = REGISTRY.register("lithuimblock", LithuimblockBlock::new);
		LITHUIM_ORE = REGISTRY.register("lithuim_ore", LithuimOreBlock::new);
		OBSIDIAN_LITHUIM_ORE = REGISTRY.register("obsidian_lithuim_ore", ObsidianLithuimOreBlock::new);
		CERAVONIC_CRYSTAL_BRICKS_SLAB = REGISTRY.register("ceravonic_crystal_bricks_slab", CeravonicCrystalBricksSlabBlock::new);
		ZOLTIC_CRYSTAL_BRICKS_SLAB = REGISTRY.register("zoltic_crystal_bricks_slab", ZolticCrystalBricksSlabBlock::new);
		ZEILONIC_CRYSTAL_BRICK_SLAB = REGISTRY.register("zeilonic_crystal_brick_slab", ZeilonicCrystalBrickSlabBlock::new);
		FIOLIC_CRYSTAL_BRICK_SLAB = REGISTRY.register("fiolic_crystal_brick_slab", FiolicCrystalBrickSlabBlock::new);
		LASER = REGISTRY.register("laser", LaserBlock::new);
		LASER_EMITER = REGISTRY.register("laser_emiter", LaserEmiterBlock::new);
		LASER_DETECTOR = REGISTRY.register("laser_detector", LaserDetectorBlock::new);
		YTTRIUM_ORE = REGISTRY.register("yttrium_ore", YttriumOreBlock::new);
		YTTRIUM_SAND_COMPOSITE = REGISTRY.register("yttrium_sand_composite", YttriumSandCompositeBlock::new);
		YTRRIUM_GLASS = REGISTRY.register("ytrrium_glass", YtrriumGlassBlock::new);
		CHORUS_BLOOM = REGISTRY.register("chorus_bloom", ChorusBloomBlock::new);
		GOOP = REGISTRY.register("goop", GoopBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}