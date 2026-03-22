package net.luipy.endalite.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.luipy.endalite.Endalite;
import net.luipy.endalite.block.ModBlocks;
import net.luipy.endalite.item.ModItems;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SmithingTransformRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
	public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void generate(RecipeExporter exporter) {
		offerReversibleCompactingRecipes(
				exporter,
				RecipeCategory.BUILDING_BLOCKS,
				ModItems.ENDALITE,
				RecipeCategory.DECORATIONS,
				ModBlocks.ENDALITE_BLOCK.asItem());

		List<ItemConvertible> smeltables = List.of(ModItems.RAW_ENDALITE, ModBlocks.ENDALITE_ORE.asItem());
		offerSmelting(exporter, smeltables, RecipeCategory.MISC, ModItems.ENDALITE_SCRAP, 2.0F, 200, "endalite");
		offerBlasting(exporter, smeltables, RecipeCategory.MISC, ModItems.ENDALITE_SCRAP, 2.0F, 100, "endalite");

		ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDALITE)
				.input(ModItems.ENDALITE_SCRAP, 4)
				.input(Items.GOLD_INGOT, 4)
				.criterion(hasItem(ModItems.ENDALITE_SCRAP), conditionsFromItem(ModItems.ENDALITE_SCRAP))
				.criterion(hasItem(Items.GOLD_INGOT), conditionsFromItem(Items.GOLD_INGOT))
				.offerTo(exporter, Identifier.of(Endalite.MOD_ID, "endalite_ingot_from_scrap"));

		RecipeProvider.offerSmithingTemplateCopyingRecipe(
				exporter, ModItems.ENDALITE_UPGRADE_SMITHING_TEMPLATE, Items.END_STONE);

		offerEndaliteUpgrade(exporter, Items.NETHERITE_SWORD, RecipeCategory.COMBAT, ModItems.ENDALITE_SWORD);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_SHOVEL, RecipeCategory.TOOLS, ModItems.ENDALITE_SHOVEL);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_PICKAXE, RecipeCategory.TOOLS, ModItems.ENDALITE_PICKAXE);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_AXE, RecipeCategory.TOOLS, ModItems.ENDALITE_AXE);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_HOE, RecipeCategory.TOOLS, ModItems.ENDALITE_HOE);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_HELMET, RecipeCategory.COMBAT, ModItems.ENDALITE_HELMET);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_CHESTPLATE, RecipeCategory.COMBAT, ModItems.ENDALITE_CHESTPLATE);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_LEGGINGS, RecipeCategory.COMBAT, ModItems.ENDALITE_LEGGINGS);
		offerEndaliteUpgrade(exporter, Items.NETHERITE_BOOTS, RecipeCategory.COMBAT, ModItems.ENDALITE_BOOTS);
	}

	private void offerEndaliteUpgrade(RecipeExporter exporter, Item base, RecipeCategory category, Item result) {
		SmithingTransformRecipeJsonBuilder.create(
						Ingredient.ofItems(ModItems.ENDALITE_UPGRADE_SMITHING_TEMPLATE),
						Ingredient.ofItems(base),
						Ingredient.ofItems(ModItems.ENDALITE),
						category,
						result)
				.criterion(hasItem(ModItems.ENDALITE), conditionsFromItem(ModItems.ENDALITE))
				.offerTo(exporter, Identifier.of(Endalite.MOD_ID, RecipeProvider.getItemPath(result) + "_smithing"));
	}
}
