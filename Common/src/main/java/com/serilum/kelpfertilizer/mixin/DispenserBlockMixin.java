package com.serilum.kelpfertilizer.mixin;

import com.serilum.kelpfertilizer.events.KelpEvent;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = DispenserBlock.class, priority = 1001)
public class DispenserBlockMixin {
	@Inject(method = "getDispenseMethods(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;", at = @At(value = "RETURN"), cancellable = true)
	public void getDispenseMethods(ServerLevel level, ItemStack itemstack, CallbackInfoReturnable<List<DispenseBehavior>> cir) {
		cir.setReturnValue(KelpEvent.onKelpDispense(cir.getReturnValue(), itemstack));
	}
}
