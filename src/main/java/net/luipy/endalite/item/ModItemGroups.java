package net.luipy.endalite.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.luipy.endalite.Endalite;
import net.luipy.endalite.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ModItemGroups {
	public static final ItemGroup ENDALITE_GROUP =
			Registry.register(
					Registries.ITEM_GROUP,
					Identifier.of(Endalite.MOD_ID, "endaliteitems"),
					FabricItemGroup.builder()
							.icon(() -> new ItemStack(ModItems.ENDALITE))
							.displayName(Text.translatable("itemgroup.endalite.endaliteitems"))
							.entries((displayContext, entries) -> {
								entries.add(ModItems.ENDALITE);
								entries.add(ModItems.RAW_ENDALITE);
								entries.add(ModItems.ENDALITE_SCRAP);
								entries.add(ModItems.ENDALITE_UPGRADE_SMITHING_TEMPLATE);
								entries.add(ModBlocks.ENDALITE_ORE);
								entries.add(ModBlocks.ENDALITE_BLOCK);
								entries.add(ModBlocks.ENDALITE_CLUSTER);
								entries.add(ModItems.ENDALITE_SWORD);
								entries.add(ModItems.ENDALITE_SHOVEL);
								entries.add(ModItems.ENDALITE_PICKAXE);
								entries.add(ModItems.ENDALITE_AXE);
								entries.add(ModItems.ENDALITE_HOE);
								entries.add(ModItems.ENDALITE_HELMET);
								entries.add(ModItems.ENDALITE_CHESTPLATE);
								entries.add(ModItems.ENDALITE_LEGGINGS);
								entries.add(ModItems.ENDALITE_BOOTS);
							})
							.build());

	public static void register() {
		Endalite.LOGGER.info("Registered creative tab for {}", Endalite.MOD_ID);
	}
}
