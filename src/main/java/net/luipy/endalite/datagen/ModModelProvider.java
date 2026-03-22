package net.luipy.endalite.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.luipy.endalite.block.ModBlocks;
import net.luipy.endalite.item.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
	public ModModelProvider(FabricDataOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
		blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ENDALITE_BLOCK);
		blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ENDALITE_ORE);
		blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ENDALITE_CLUSTER);
	}

	@Override
	public void generateItemModels(ItemModelGenerator itemModelGenerator) {
		itemModelGenerator.register(ModItems.ENDALITE, Models.GENERATED);
		itemModelGenerator.register(ModItems.RAW_ENDALITE, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_SCRAP, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_SWORD, Models.HANDHELD);
		itemModelGenerator.register(ModItems.ENDALITE_SHOVEL, Models.HANDHELD);
		itemModelGenerator.register(ModItems.ENDALITE_PICKAXE, Models.HANDHELD);
		itemModelGenerator.register(ModItems.ENDALITE_AXE, Models.HANDHELD);
		itemModelGenerator.register(ModItems.ENDALITE_HOE, Models.HANDHELD);
		itemModelGenerator.register(ModItems.ENDALITE_HELMET, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_CHESTPLATE, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_LEGGINGS, Models.GENERATED);
		itemModelGenerator.register(ModItems.ENDALITE_BOOTS, Models.GENERATED);
	}
}
