package net.luipy.endalite.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.luipy.endalite.Endalite;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.item.SwordItem;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;

public final class ModItems {

	public static final Item ENDALITE_SCRAP = registerItems(
			"endalite_scrap",
			new Item(new Item.Settings().rarity(Rarity.RARE).fireproof()));

	public static final Item RAW_ENDALITE = registerItems(
			"raw_endalite",
			new Item(new Item.Settings().rarity(Rarity.UNCOMMON).fireproof()));

	public static final Item ENDALITE = registerItems(
			"endalite",
			new Item(new Item.Settings().rarity(Rarity.EPIC).fireproof()));

	public static final RegistryEntry.Reference<ArmorMaterial> ENDALITE_ARMOR_MATERIAL =
			Registry.registerReference(
					Registries.ARMOR_MATERIAL,
					Identifier.of(Endalite.MOD_ID, "endalite"),
					new ArmorMaterial(
							Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
								map.put(ArmorItem.Type.BOOTS, 4);
								map.put(ArmorItem.Type.LEGGINGS, 7);
								map.put(ArmorItem.Type.CHESTPLATE, 9);
								map.put(ArmorItem.Type.HELMET, 4);
							}),
							18,
							SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
							() -> Ingredient.ofItems(ENDALITE),
							List.of(new ArmorMaterial.Layer(Identifier.of(Endalite.MOD_ID, "endalite"))),
							3.5F,
							0.15F));

	public static final SmithingTemplateItem ENDALITE_UPGRADE_SMITHING_TEMPLATE = registerSmithingTemplate(
			"endalite_upgrade_smithing_template",
			ModSmithingTemplates.createEndaliteUpgrade());

	public static final Item ENDALITE_SWORD = registerItems(
			"endalite_sword",
			new SwordItem(
					ModToolMaterials.ENDALITE,
					new Item.Settings()
							.fireproof()
							.attributeModifiers(
									SwordItem.createAttributeModifiers(ModToolMaterials.ENDALITE, 4, -2.4F))));

	public static final Item ENDALITE_SHOVEL = registerItems(
			"endalite_shovel",
			new ShovelItem(
					ModToolMaterials.ENDALITE,
					new Item.Settings()
							.fireproof()
							.attributeModifiers(
									ShovelItem.createAttributeModifiers(ModToolMaterials.ENDALITE, 1.5F, -3.0F))));

	public static final Item ENDALITE_PICKAXE = registerItems(
			"endalite_pickaxe",
			new PickaxeItem(
					ModToolMaterials.ENDALITE,
					new Item.Settings()
							.fireproof()
							.attributeModifiers(
									PickaxeItem.createAttributeModifiers(ModToolMaterials.ENDALITE, 1.2F, -2.7F))));

	public static final Item ENDALITE_AXE = registerItems(
			"endalite_axe",
			new AxeItem(
					ModToolMaterials.ENDALITE,
					new Item.Settings()
							.fireproof()
							.attributeModifiers(
									AxeItem.createAttributeModifiers(ModToolMaterials.ENDALITE, 5.5F, -3.0F))));

	public static final Item ENDALITE_HOE = registerItems(
			"endalite_hoe",
			new HoeItem(
					ModToolMaterials.ENDALITE,
					new Item.Settings()
							.fireproof()
							.attributeModifiers(
									HoeItem.createAttributeModifiers(ModToolMaterials.ENDALITE, -4.0F, 0.0F))));

	public static final Item ENDALITE_HELMET = registerItems(
			"endalite_helmet",
			new ArmorItem(
					ENDALITE_ARMOR_MATERIAL,
					ArmorItem.Type.HELMET,
					new Item.Settings()
							.fireproof()
							.maxDamage(ArmorItem.Type.HELMET.getMaxDamage(40))));

	public static final Item ENDALITE_CHESTPLATE = registerItems(
			"endalite_chestplate",
			new ArmorItem(
					ENDALITE_ARMOR_MATERIAL,
					ArmorItem.Type.CHESTPLATE,
					new Item.Settings()
							.fireproof()
							.maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(40))));

	public static final Item ENDALITE_LEGGINGS = registerItems(
			"endalite_leggings",
			new ArmorItem(
					ENDALITE_ARMOR_MATERIAL,
					ArmorItem.Type.LEGGINGS,
					new Item.Settings()
							.fireproof()
							.maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(40))));

	public static final Item ENDALITE_BOOTS = registerItems(
			"endalite_boots",
			new ArmorItem(
					ENDALITE_ARMOR_MATERIAL,
					ArmorItem.Type.BOOTS,
					new Item.Settings()
							.fireproof()
							.maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(40))));

	private static Item registerItems(String name, Item item) {
		return Registry.register(Registries.ITEM, Identifier.of(Endalite.MOD_ID, name), item);
	}

	private static SmithingTemplateItem registerSmithingTemplate(String name, SmithingTemplateItem item) {
		return Registry.register(Registries.ITEM, Identifier.of(Endalite.MOD_ID, name), item);
	}

	public static void registerModItems() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
			entries.add(ENDALITE);
			entries.add(RAW_ENDALITE);
			entries.add(ENDALITE_SCRAP);
			entries.add(ENDALITE_UPGRADE_SMITHING_TEMPLATE);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			entries.add(ENDALITE_SWORD);
			entries.add(ENDALITE_HELMET);
			entries.add(ENDALITE_CHESTPLATE);
			entries.add(ENDALITE_LEGGINGS);
			entries.add(ENDALITE_BOOTS);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
			entries.add(ENDALITE_SHOVEL);
			entries.add(ENDALITE_PICKAXE);
			entries.add(ENDALITE_AXE);
			entries.add(ENDALITE_HOE);
		});
	}
}
