package net.mcreator.endmod.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.endmod.init.EndModModFluids;

public class GoopItem extends BucketItem {
	public GoopItem() {
		super(EndModModFluids.GOOP.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}