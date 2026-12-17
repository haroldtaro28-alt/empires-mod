package com.mirrormod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MirrorMod implements ModInitializer {
	public static final String MOD_ID = "mirrormod";

	public static final Block MIRROR_BLOCK = new Block(
		AbstractBlock.Settings.create()
			.mapColor(MapColor.LIGHT_BLUE_GRAY)
			.strength(0.6f)
			.sounds(BlockSoundGroup.GLASS)
			.luminance(state -> 7)       // glows softly so the reflections look bright
			.requiresTool());

	public static final Item MIRROR_BLOCK_ITEM = new BlockItem(MIRROR_BLOCK, new Item.Settings());
	public static final Item ROOM_WAND = new MirrorRoomWandItem(new Item.Settings().maxDamage(32).maxCount(1));

	public static final ItemGroup GROUP = FabricItemGroup.builder()
		.displayName(Text.translatable("itemGroup.mirrormod"))
		.icon(() -> new ItemStack(ROOM_WAND))
		.entries((ctx, entries) -> {
			entries.add(MIRROR_BLOCK_ITEM);
			entries.add(ROOM_WAND);
		})
		.build();

	@Override
	public void onInitialize() {
		Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, "mirror_block"), MIRROR_BLOCK);
		Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "mirror_block"), MIRROR_BLOCK_ITEM);
		Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "room_wand"), ROOM_WAND);
		Registry.register(Registries.ITEM_GROUP, Identifier.of(MOD_ID, "main"), GROUP);
	}
}
