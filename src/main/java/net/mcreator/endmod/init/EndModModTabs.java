/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.endmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.endmod.EndModMod;

@EventBusSubscriber
public class EndModModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EndModMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(EndModModBlocks.CHORUS_WOOD.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_LOG.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_PLANKS.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_STAIRS.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_SLAB.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_FENCE.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_FENCE_GATE.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_PRESSURE_PLATE.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_BUTTON.get().asItem());
			tabData.accept(EndModModBlocks.STRIPPED_CHORUS_LOG.get().asItem());
			tabData.accept(EndModModBlocks.STRIPPED_CHORUS_WOOD.get().asItem());
			tabData.accept(EndModModBlocks.LITHUIMBLOCK.get().asItem());
			tabData.accept(EndModModBlocks.YTTRIUM_SAND_COMPOSITE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(EndModModBlocks.CHORUS_LEAVES.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_GRASS_PLANT.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_GRASS.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_DAISY.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_SAPPLING.get().asItem());
			tabData.accept(EndModModBlocks.CERAVONIC_CRYSTAL_BLOCK.get().asItem());
			tabData.accept(EndModModBlocks.ZOLTIC_CRYSTAL_BLOCK.get().asItem());
			tabData.accept(EndModModBlocks.ZEILONIC_CRYSTAL_BLOCK.get().asItem());
			tabData.accept(EndModModBlocks.FIOLIC_CRYSTAL_BLOCK.get().asItem());
			tabData.accept(EndModModBlocks.CERAVONIC_CRYSTAL.get().asItem());
			tabData.accept(EndModModBlocks.ZOLTIC_CRYSTAL.get().asItem());
			tabData.accept(EndModModBlocks.ZIELONIC_CRYSTAL.get().asItem());
			tabData.accept(EndModModBlocks.FIOLIC_CRYSTAL.get().asItem());
			tabData.accept(EndModModBlocks.CERAVONIC_CRYSTAL_BRICKS.get().asItem());
			tabData.accept(EndModModBlocks.ZOLTIC_CRYSTAL_BRICKS.get().asItem());
			tabData.accept(EndModModBlocks.ZEILONIC_CRYSTAL_BRICKS.get().asItem());
			tabData.accept(EndModModBlocks.FIOLIC_CRYSTAL_BRICKS.get().asItem());
			tabData.accept(EndModModBlocks.CERAVONIC_CRYSTAL_STAIRS.get().asItem());
			tabData.accept(EndModModBlocks.ZOLTIC_CRYSTAL_STAIRS.get().asItem());
			tabData.accept(EndModModBlocks.ZEILONIC_CRYSTAL_STAIRS.get().asItem());
			tabData.accept(EndModModBlocks.FIOLIC_CRYSTAL_STAIRS.get().asItem());
			tabData.accept(EndModModBlocks.LITHUIM_ORE.get().asItem());
			tabData.accept(EndModModBlocks.OBSIDIAN_LITHUIM_ORE.get().asItem());
			tabData.accept(EndModModBlocks.CERAVONIC_CRYSTAL_BRICKS_SLAB.get().asItem());
			tabData.accept(EndModModBlocks.ZOLTIC_CRYSTAL_BRICKS_SLAB.get().asItem());
			tabData.accept(EndModModBlocks.ZEILONIC_CRYSTAL_BRICK_SLAB.get().asItem());
			tabData.accept(EndModModBlocks.FIOLIC_CRYSTAL_BRICK_SLAB.get().asItem());
			tabData.accept(EndModModBlocks.YTTRIUM_ORE.get().asItem());
			tabData.accept(EndModModBlocks.CHORUS_BLOOM.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(EndModModItems.GOOP_BUCKET.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(EndModModItems.GRIMBLE_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(EndModModItems.LITHIUM_CHUNK.get());
			tabData.accept(EndModModItems.YTTRIUM_CRYSTAL.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
			tabData.accept(EndModModBlocks.LASER_EMITER.get().asItem());
			tabData.accept(EndModModBlocks.LASER_DETECTOR.get().asItem());
		}
	}
}