/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.BlockItem;

import net.mcreator.endmod.item.YttriumCrystalItem;
import net.mcreator.endmod.item.LithiumChunkItem;
import net.mcreator.endmod.item.GoopItem;
import net.mcreator.endmod.EndModMod;

public class EndModModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(EndModMod.MODID);
	public static final DeferredItem<Item> CHORUS_WOOD;
	public static final DeferredItem<Item> CHORUS_LOG;
	public static final DeferredItem<Item> CHORUS_PLANKS;
	public static final DeferredItem<Item> CHORUS_LEAVES;
	public static final DeferredItem<Item> CHORUS_STAIRS;
	public static final DeferredItem<Item> CHORUS_SLAB;
	public static final DeferredItem<Item> CHORUS_FENCE;
	public static final DeferredItem<Item> CHORUS_FENCE_GATE;
	public static final DeferredItem<Item> CHORUS_PRESSURE_PLATE;
	public static final DeferredItem<Item> CHORUS_BUTTON;
	public static final DeferredItem<Item> STRIPPED_CHORUS_LOG;
	public static final DeferredItem<Item> STRIPPED_CHORUS_WOOD;
	public static final DeferredItem<Item> CHORUS_DOOR;
	public static final DeferredItem<Item> CHORUS_TRAPDOOR;
	public static final DeferredItem<Item> CHORUS_GRASS_PLANT;
	public static final DeferredItem<Item> CHORUS_GRASS;
	public static final DeferredItem<Item> CHORUS_DAISY;
	public static final DeferredItem<Item> CHORUS_SAPPLING;
	public static final DeferredItem<Item> CERAVONIC_CRYSTAL_BLOCK;
	public static final DeferredItem<Item> ZOLTIC_CRYSTAL_BLOCK;
	public static final DeferredItem<Item> ZEILONIC_CRYSTAL_BLOCK;
	public static final DeferredItem<Item> FIOLIC_CRYSTAL_BLOCK;
	public static final DeferredItem<Item> CERAVONIC_CRYSTAL;
	public static final DeferredItem<Item> ZOLTIC_CRYSTAL;
	public static final DeferredItem<Item> ZIELONIC_CRYSTAL;
	public static final DeferredItem<Item> FIOLIC_CRYSTAL;
	public static final DeferredItem<Item> CERAVONIC_CRYSTAL_BRICKS;
	public static final DeferredItem<Item> ZOLTIC_CRYSTAL_BRICKS;
	public static final DeferredItem<Item> ZEILONIC_CRYSTAL_BRICKS;
	public static final DeferredItem<Item> FIOLIC_CRYSTAL_BRICKS;
	public static final DeferredItem<Item> CERAVONIC_CRYSTAL_STAIRS;
	public static final DeferredItem<Item> ZOLTIC_CRYSTAL_STAIRS;
	public static final DeferredItem<Item> ZEILONIC_CRYSTAL_STAIRS;
	public static final DeferredItem<Item> FIOLIC_CRYSTAL_STAIRS;
	public static final DeferredItem<Item> LITHIUM_CHUNK;
	public static final DeferredItem<Item> LITHUIMBLOCK;
	public static final DeferredItem<Item> LITHUIM_ORE;
	public static final DeferredItem<Item> OBSIDIAN_LITHUIM_ORE;
	public static final DeferredItem<Item> CERAVONIC_CRYSTAL_BRICKS_SLAB;
	public static final DeferredItem<Item> ZOLTIC_CRYSTAL_BRICKS_SLAB;
	public static final DeferredItem<Item> ZEILONIC_CRYSTAL_BRICK_SLAB;
	public static final DeferredItem<Item> FIOLIC_CRYSTAL_BRICK_SLAB;
	public static final DeferredItem<Item> LASER_EMITER;
	public static final DeferredItem<Item> LASER_DETECTOR;
	public static final DeferredItem<Item> YTTRIUM_CRYSTAL;
	public static final DeferredItem<Item> YTTRIUM_ORE;
	public static final DeferredItem<Item> YTTRIUM_SAND_COMPOSITE;
	public static final DeferredItem<Item> YTRRIUM_GLASS;
	public static final DeferredItem<Item> CHORUS_BLOOM;
	public static final DeferredItem<Item> GRIMBLE_SPAWN_EGG;
	public static final DeferredItem<Item> GOOP_BUCKET;
	static {
		CHORUS_WOOD = block(EndModModBlocks.CHORUS_WOOD);
		CHORUS_LOG = block(EndModModBlocks.CHORUS_LOG);
		CHORUS_PLANKS = block(EndModModBlocks.CHORUS_PLANKS);
		CHORUS_LEAVES = block(EndModModBlocks.CHORUS_LEAVES);
		CHORUS_STAIRS = block(EndModModBlocks.CHORUS_STAIRS);
		CHORUS_SLAB = block(EndModModBlocks.CHORUS_SLAB);
		CHORUS_FENCE = block(EndModModBlocks.CHORUS_FENCE);
		CHORUS_FENCE_GATE = block(EndModModBlocks.CHORUS_FENCE_GATE);
		CHORUS_PRESSURE_PLATE = block(EndModModBlocks.CHORUS_PRESSURE_PLATE);
		CHORUS_BUTTON = block(EndModModBlocks.CHORUS_BUTTON);
		STRIPPED_CHORUS_LOG = block(EndModModBlocks.STRIPPED_CHORUS_LOG);
		STRIPPED_CHORUS_WOOD = block(EndModModBlocks.STRIPPED_CHORUS_WOOD);
		CHORUS_DOOR = doubleBlock(EndModModBlocks.CHORUS_DOOR);
		CHORUS_TRAPDOOR = block(EndModModBlocks.CHORUS_TRAPDOOR);
		CHORUS_GRASS_PLANT = block(EndModModBlocks.CHORUS_GRASS_PLANT);
		CHORUS_GRASS = block(EndModModBlocks.CHORUS_GRASS);
		CHORUS_DAISY = block(EndModModBlocks.CHORUS_DAISY);
		CHORUS_SAPPLING = block(EndModModBlocks.CHORUS_SAPPLING);
		CERAVONIC_CRYSTAL_BLOCK = block(EndModModBlocks.CERAVONIC_CRYSTAL_BLOCK);
		ZOLTIC_CRYSTAL_BLOCK = block(EndModModBlocks.ZOLTIC_CRYSTAL_BLOCK);
		ZEILONIC_CRYSTAL_BLOCK = block(EndModModBlocks.ZEILONIC_CRYSTAL_BLOCK);
		FIOLIC_CRYSTAL_BLOCK = block(EndModModBlocks.FIOLIC_CRYSTAL_BLOCK);
		CERAVONIC_CRYSTAL = block(EndModModBlocks.CERAVONIC_CRYSTAL);
		ZOLTIC_CRYSTAL = block(EndModModBlocks.ZOLTIC_CRYSTAL);
		ZIELONIC_CRYSTAL = block(EndModModBlocks.ZIELONIC_CRYSTAL);
		FIOLIC_CRYSTAL = block(EndModModBlocks.FIOLIC_CRYSTAL);
		CERAVONIC_CRYSTAL_BRICKS = block(EndModModBlocks.CERAVONIC_CRYSTAL_BRICKS);
		ZOLTIC_CRYSTAL_BRICKS = block(EndModModBlocks.ZOLTIC_CRYSTAL_BRICKS);
		ZEILONIC_CRYSTAL_BRICKS = block(EndModModBlocks.ZEILONIC_CRYSTAL_BRICKS);
		FIOLIC_CRYSTAL_BRICKS = block(EndModModBlocks.FIOLIC_CRYSTAL_BRICKS);
		CERAVONIC_CRYSTAL_STAIRS = block(EndModModBlocks.CERAVONIC_CRYSTAL_STAIRS);
		ZOLTIC_CRYSTAL_STAIRS = block(EndModModBlocks.ZOLTIC_CRYSTAL_STAIRS);
		ZEILONIC_CRYSTAL_STAIRS = block(EndModModBlocks.ZEILONIC_CRYSTAL_STAIRS);
		FIOLIC_CRYSTAL_STAIRS = block(EndModModBlocks.FIOLIC_CRYSTAL_STAIRS);
		LITHIUM_CHUNK = REGISTRY.register("lithium_chunk", LithiumChunkItem::new);
		LITHUIMBLOCK = block(EndModModBlocks.LITHUIMBLOCK);
		LITHUIM_ORE = block(EndModModBlocks.LITHUIM_ORE);
		OBSIDIAN_LITHUIM_ORE = block(EndModModBlocks.OBSIDIAN_LITHUIM_ORE);
		CERAVONIC_CRYSTAL_BRICKS_SLAB = block(EndModModBlocks.CERAVONIC_CRYSTAL_BRICKS_SLAB);
		ZOLTIC_CRYSTAL_BRICKS_SLAB = block(EndModModBlocks.ZOLTIC_CRYSTAL_BRICKS_SLAB);
		ZEILONIC_CRYSTAL_BRICK_SLAB = block(EndModModBlocks.ZEILONIC_CRYSTAL_BRICK_SLAB);
		FIOLIC_CRYSTAL_BRICK_SLAB = block(EndModModBlocks.FIOLIC_CRYSTAL_BRICK_SLAB);
		LASER_EMITER = block(EndModModBlocks.LASER_EMITER);
		LASER_DETECTOR = block(EndModModBlocks.LASER_DETECTOR);
		YTTRIUM_CRYSTAL = REGISTRY.register("yttrium_crystal", YttriumCrystalItem::new);
		YTTRIUM_ORE = block(EndModModBlocks.YTTRIUM_ORE);
		YTTRIUM_SAND_COMPOSITE = block(EndModModBlocks.YTTRIUM_SAND_COMPOSITE);
		YTRRIUM_GLASS = block(EndModModBlocks.YTRRIUM_GLASS);
		CHORUS_BLOOM = block(EndModModBlocks.CHORUS_BLOOM);
		GRIMBLE_SPAWN_EGG = REGISTRY.register("grimble_spawn_egg", () -> new DeferredSpawnEggItem(EndModModEntities.GRIMBLE, -2433643, -4301318, new Item.Properties()));
		GOOP_BUCKET = REGISTRY.register("goop_bucket", GoopItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), GOOP_BUCKET.get());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block) {
		return doubleBlock(block, new Item.Properties());
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), properties));
	}
}