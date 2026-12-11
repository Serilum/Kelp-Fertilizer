package com.serilum.kelpfertilizer.events;

import com.serilum.collective.functions.CropFunctions;
import com.serilum.collective.globalcallbacks.GlobalCropCallback;

import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.GrowPlantDispenseBehavior;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class KelpEvent {
	public static boolean onKelpUse(Level level, Player player, InteractionHand hand, BlockPos pos, BlockHitResult hitVec) {
		if (level.isClientSide()) {
			return true;
		}
		
		ItemStack itemstack = player.getItemInHand(hand);
		if (!itemstack.getItem().equals(Items.KELP)) {
			return true;
		}

		BlockState blockState = level.getBlockState(pos);
		if (blockState.getBlock() instanceof BonemealableBlock) {
			GlobalCropCallback.ON_GENERAL_BONE_MEAL_APPLY.invoker().onGeneralBoneMealApply(level, pos, blockState, itemstack);
		}

		if (CropFunctions.applyBonemeal(itemstack, level, pos, player)) {
			level.levelEvent(LevelEvent.PARTICLES_AND_SOUND_PLANT_GROWTH, pos, 15);
			player.swing(hand, SwingAnimation.DEFAULT, false);
			return true;
		}
		
		return true;
	}

	public static List<DispenseBehavior> onKelpDispense(List<DispenseBehavior> behaviours, ItemStack itemstack) {
		if (!behaviours.isEmpty()) {
			return behaviours;
		}

		if (!itemstack.getItem().equals(Items.KELP)) {
			return behaviours;
		}

		return List.of(GrowPlantDispenseBehavior.INSTANCE);
	}
}