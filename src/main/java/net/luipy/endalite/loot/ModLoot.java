package net.luipy.endalite.loot;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.luipy.endalite.item.ModItems;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModLoot {
	private ModLoot() {
	}

	public static void register() {
		LootTableEvents.MODIFY.register(
				(key, tableBuilder, source, registries) -> {
					if (!key.equals(
							RegistryKey.of(
									RegistryKeys.LOOT_TABLE,
									Identifier.ofVanilla("chests/end_city_treasure")))) {
						return;
					}
					tableBuilder.pool(
							LootPool.builder()
									.rolls(ConstantLootNumberProvider.create(1))
									.conditionally(RandomChanceLootCondition.builder(0.035F))
									.with(
											ItemEntry.builder(ModItems.ENDALITE)
													.apply(
															SetCountLootFunction.builder(
																	UniformLootNumberProvider.create(1.0F, 2.0F)))));
					tableBuilder.pool(
							LootPool.builder()
									.rolls(ConstantLootNumberProvider.create(1))
									.conditionally(RandomChanceLootCondition.builder(0.06F))
									.with(ItemEntry.builder(ModItems.ENDALITE_UPGRADE_SMITHING_TEMPLATE)));
				});
	}
}
