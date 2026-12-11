package com.serilum.kelpfertilizer.dispenser;

import com.serilum.kelpfertilizer.data.Constants;
import com.serilum.kelpfertilizer.util.Reference;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;

public class RecipeManager {
	public static void initDispenserBehavior() {
		try {
			DispenserBlock.registerBehavior(Items.KELP, new BehaviourKelpDispenser(Items.KELP));
		}
		catch (ArrayIndexOutOfBoundsException ex) {
			Constants.logger.warn("[" + Reference.NAME + "] Something went wrong when adding the kelp behaviour to dispensers.");
		}
	}
}
