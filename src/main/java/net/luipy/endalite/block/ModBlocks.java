package net.luipy.endalite.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.luipy.endalite.Endalite;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public final class ModBlocks {

	public static final Block ENDALITE_ORE = registerBlock(
			"endalite_ore",
			new ExperienceDroppingBlock(
					UniformIntProvider.create(3, 7),
					AbstractBlock.Settings.create()
							.strength(40.0F, 1200.0F)
							.requiresTool()
							.sounds(BlockSoundGroup.STONE)));

	public static final Block ENDALITE_BLOCK = registerBlock(
			"endalite_block",
			new Block(
					AbstractBlock.Settings.create()
							.strength(50.0F, 1200.0F)
							.requiresTool()
							.sounds(BlockSoundGroup.NETHERITE)));

	public static final Block ENDALITE_CLUSTER = registerBlock(
			"endalite_cluster",
			new ExperienceDroppingBlock(
					UniformIntProvider.create(2, 5),
					AbstractBlock.Settings.create()
							.strength(35.0F, 1200.0F)
							.requiresTool()
							.sounds(BlockSoundGroup.STONE)));

	private static Block registerBlock(String name, Block block) {
		registerBlockItem(name, block);
		return Registry.register(Registries.BLOCK, Identifier.of(Endalite.MOD_ID, name), block);
	}

	private static void registerBlockItem(String name, Block block) {
		Registry.register(
				Registries.ITEM,
				Identifier.of(Endalite.MOD_ID, name),
				new BlockItem(block, new Item.Settings().fireproof()));
	}

	public static void registerModBlocks() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
			entries.add(ENDALITE_ORE);
			entries.add(ENDALITE_BLOCK);
			entries.add(ENDALITE_CLUSTER);
		});
	}
}
