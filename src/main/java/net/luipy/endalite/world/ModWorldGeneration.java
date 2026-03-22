package net.luipy.endalite.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.luipy.endalite.Endalite;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public final class ModWorldGeneration {
	private ModWorldGeneration() {
	}

	public static void register() {
		RegistryKey<net.minecraft.world.gen.feature.PlacedFeature> oreKey =
				RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Endalite.MOD_ID, "placed_endalite_ore"));
		RegistryKey<net.minecraft.world.gen.feature.PlacedFeature> clusterKey =
				RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Endalite.MOD_ID, "placed_endalite_cluster"));

		var outerEndIslands =
				BiomeSelectors.includeByKey(
						BiomeKeys.END_HIGHLANDS,
						BiomeKeys.END_MIDLANDS,
						BiomeKeys.END_BARRENS,
						BiomeKeys.SMALL_END_ISLANDS);

		BiomeModifications.addFeature(
				outerEndIslands, GenerationStep.Feature.UNDERGROUND_ORES, oreKey);
		BiomeModifications.addFeature(
				outerEndIslands, GenerationStep.Feature.UNDERGROUND_ORES, clusterKey);

		Endalite.LOGGER.info("Registered End Endalite placed features");
	}
}
