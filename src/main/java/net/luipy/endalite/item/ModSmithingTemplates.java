package net.luipy.endalite.item;

import net.luipy.endalite.Endalite;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.List;

public final class ModSmithingTemplates {
	private ModSmithingTemplates() {
	}

	public static SmithingTemplateItem createEndaliteUpgrade() {
		return new SmithingTemplateItem(
				appliesToText(),
				ingredientsText(),
				titleText(),
				baseSlotDescriptionText(),
				additionsSlotDescriptionText(),
				baseEmptyIcons(),
				additionEmptyIcons());
	}

	private static Text appliesToText() {
		return Text.translatable(
				Util.createTranslationKey("item", Identifier.of(Endalite.MOD_ID, "smithing_template.endalite_upgrade.applies_to")));
	}

	private static Text ingredientsText() {
		return Text.translatable(
				Util.createTranslationKey("item", Identifier.of(Endalite.MOD_ID, "smithing_template.endalite_upgrade.ingredients")));
	}

	private static Text titleText() {
		return Text.translatable(Util.createTranslationKey("item", Identifier.of(Endalite.MOD_ID, "smithing_template.endalite_upgrade")))
				.formatted(Formatting.GRAY);
	}

	private static Text baseSlotDescriptionText() {
		return Text.translatable(
				Util.createTranslationKey("item", Identifier.of(Endalite.MOD_ID, "smithing_template.endalite_upgrade.base_slot_description")));
	}

	private static Text additionsSlotDescriptionText() {
		return Text.translatable(
				Util.createTranslationKey("item", Identifier.of(Endalite.MOD_ID, "smithing_template.endalite_upgrade.additions_slot_description")));
	}

	private static List<Identifier> baseEmptyIcons() {
		return List.of(
				Identifier.ofVanilla("item/empty_armor_slot_helmet"),
				Identifier.ofVanilla("item/empty_armor_slot_chestplate"),
				Identifier.ofVanilla("item/empty_armor_slot_leggings"),
				Identifier.ofVanilla("item/empty_armor_slot_boots"),
				Identifier.ofVanilla("item/empty_slot_sword"),
				Identifier.ofVanilla("item/empty_slot_pickaxe"),
				Identifier.ofVanilla("item/empty_slot_axe"),
				Identifier.ofVanilla("item/empty_slot_shovel"),
				Identifier.ofVanilla("item/empty_slot_hoe"));
	}

	private static List<Identifier> additionEmptyIcons() {
		return List.of(Identifier.ofVanilla("item/empty_slot_ingot"));
	}
}
