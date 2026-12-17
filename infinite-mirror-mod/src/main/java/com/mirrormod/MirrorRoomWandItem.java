package com.mirrormod;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.Random;

/** Right-click: instantly builds a hollow mirror cube around you (the "7 second build"). */
public class MirrorRoomWandItem extends Item {
	private static final int HALF = 6;          // room is 13x13x13 outside, 11x11x11 inside
	private static final int LIGHTS = 40;       // glowing points scattered inside

	public MirrorRoomWandItem(Settings settings) {
		super(settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
		ItemStack stack = player.getStackInHand(hand);
		if (world.isClient) return TypedActionResult.success(stack);

		BlockPos c = player.getBlockPos().up(HALF - 1);   // player stands near the floor
		Direction facing = player.getHorizontalFacing();
		BlockPos doorBase = c.offset(facing, HALF).down(HALF - 1);

		for (int x = -HALF; x <= HALF; x++)
			for (int y = -HALF; y <= HALF; y++)
				for (int z = -HALF; z <= HALF; z++) {
					boolean shell = Math.abs(x) == HALF || Math.abs(y) == HALF || Math.abs(z) == HALF;
					BlockPos p = c.add(x, y, z);
					if (shell) world.setBlockState(p, MirrorMod.MIRROR_BLOCK.getDefaultState());
					else world.setBlockState(p, Blocks.AIR.getDefaultState());
				}

		// small doorway in front of the player so you can leave
		world.setBlockState(doorBase, Blocks.AIR.getDefaultState());
		world.setBlockState(doorBase.up(), Blocks.AIR.getDefaultState());

		// floating glow points (like the sparkles in the video)
		Random rnd = new Random(c.asLong());
		int inner = HALF - 2;
		for (int i = 0; i < LIGHTS; i++) {
			BlockPos p = c.add(rnd.nextInt(inner * 2 + 1) - inner, rnd.nextInt(inner * 2 + 1) - inner, rnd.nextInt(inner * 2 + 1) - inner);
			if (p.getSquaredDistance(player.getBlockPos()) > 4)
				world.setBlockState(p, Blocks.SEA_LANTERN.getDefaultState());
		}

		world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 1.0f, 0.6f);
		player.sendMessage(Text.translatable("message.mirrormod.built"), true);
		player.getItemCooldownManager().set(this, 40);
		stack.damage(1, player, hand == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
		return TypedActionResult.success(stack);
	}
}
