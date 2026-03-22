package net.luipy.endalite.item;

import com.google.common.base.Suppliers;
import net.luipy.endalite.util.ModTags;
import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.function.Supplier;

public enum ModToolMaterials implements ToolMaterial {
	ENDALITE(
			ModTags.Blocks.INCORRECT_FOR_ENDALITE_TOOLS,
			2200,
			10.0F,
			4.5F,
			18,
			Suppliers.memoize(
					() -> Ingredient.ofItems(Registries.ITEM.get(Identifier.of("endalite", "endalite")))));

	private final net.minecraft.registry.tag.TagKey<Block> inverseTag;
	private final int durability;
	private final float miningSpeed;
	private final float attackDamage;
	private final int enchantability;
	private final Supplier<Ingredient> repairIngredient;

	ModToolMaterials(
			net.minecraft.registry.tag.TagKey<Block> inverseTag,
			int durability,
			float miningSpeed,
			float attackDamage,
			int enchantability,
			Supplier<Ingredient> repairIngredient) {
		this.inverseTag = inverseTag;
		this.durability = durability;
		this.miningSpeed = miningSpeed;
		this.attackDamage = attackDamage;
		this.enchantability = enchantability;
		this.repairIngredient = repairIngredient;
	}

	@Override
	public int getDurability() {
		return durability;
	}

	@Override
	public float getMiningSpeedMultiplier() {
		return miningSpeed;
	}

	@Override
	public float getAttackDamage() {
		return attackDamage;
	}

	@Override
	public net.minecraft.registry.tag.TagKey<Block> getInverseTag() {
		return inverseTag;
	}

	@Override
	public int getEnchantability() {
		return enchantability;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return repairIngredient.get();
	}
}
