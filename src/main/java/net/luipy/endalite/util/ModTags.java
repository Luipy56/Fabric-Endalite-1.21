package net.luipy.endalite.util;

import net.luipy.endalite.Endalite;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static class Blocks {

        public static final TagKey<Block> NEEDS_ENDALITE_TOOL = createTag("needs_endalite_tool");
        /** Blocks mined incorrectly with Endalite-tier tools (usually empty; mirrors vanilla inverse tags). */
        public static final TagKey<Block> INCORRECT_FOR_ENDALITE_TOOLS = createTag("incorrect_for_endalite_tools");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Endalite.MOD_ID, name));
        }
    }

    public static class Items {

        public static final TagKey<Item> ENDALITE_INGOTS = createTag("endalite_ingots");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Endalite.MOD_ID, name));
        }
    }
}
