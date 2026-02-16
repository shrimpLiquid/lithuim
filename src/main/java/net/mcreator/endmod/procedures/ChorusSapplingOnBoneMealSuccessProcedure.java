package net.mcreator.endmod.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class ChorusSapplingOnBoneMealSuccessProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double rot = 0;
		double tree = 0;
		rot = Mth.nextInt(RandomSource.create(), 0, 4);
		tree = Mth.nextInt(RandomSource.create(), 0, 4);
		if (0 == tree) {
			if (0 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree3sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -4, y, z + -3), BlockPos.containing(x + -4, y, z + -3), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (1 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree3sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 3, y, z + -4), BlockPos.containing(x + 3, y, z + -4), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (2 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree3sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 4, y, z + 3), BlockPos.containing(x + 4, y, z + 3), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (3 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree3sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -3, y, z + 4), BlockPos.containing(x + -3, y, z + 4),
								new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
					}
				}
			}
		} else if (1 == tree) {
			if (0 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree1sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -3, y, z + -3), BlockPos.containing(x + -3, y, z + -3), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (1 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree1sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 3, y, z + -3), BlockPos.containing(x + 3, y, z + -3), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (2 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree1sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 3, y, z + 3), BlockPos.containing(x + 3, y, z + 3), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (3 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree1sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -3, y, z + 3), BlockPos.containing(x + -3, y, z + 3),
								new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
					}
				}
			}
		} else if (2 == rot) {
			if (0 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree2sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -3, y, z + -3), BlockPos.containing(x + -3, y, z + -3), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (1 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree2sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 3, y, z + -3), BlockPos.containing(x + 3, y, z + -3), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (2 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree2sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 3, y, z + 3), BlockPos.containing(x + 3, y, z + 3), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.random, 3);
					}
				}
			} else if (3 == rot) {
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("end_mod", "tree2sap"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + -3, y, z + 3), BlockPos.containing(x + -3, y, z + 3),
								new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
					}
				}
			}
		}
	}
}