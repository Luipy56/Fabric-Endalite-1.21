package net.luipy.endalite.world;

import net.luipy.endalite.Endalite;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.OreFeatureConfig;

public final class ModFeatures {
	public static final Feature<OreFeatureConfig> EXPOSED_SCATTERED_ORE =
			Registry.register(
					Registries.FEATURE,
					Identifier.of(Endalite.MOD_ID, "exposed_scattered_ore"),
					new ExposedEndStoneOreFeature());

	private ModFeatures() {
	}

	public static void register() {
	}
}
