package io.github.junyali.jobscape.effect.custom;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class UnemploymentEffect extends MobEffect {
	public UnemploymentEffect(MobEffectCategory category, int colour) {
		super(category, colour);
	}

	private static final Set<Item> VALUABLE_ITEMS = Set.of(
			Items.GOLD_ORE,
			Items.DEEPSLATE_GOLD_ORE,
			Items.RAW_GOLD,
			Items.RAW_GOLD_BLOCK,
			Items.GOLD_INGOT,
			Items.GOLD_BLOCK,
			Items.GOLD_NUGGET,

			Items.IRON_ORE,
			Items.DEEPSLATE_IRON_ORE,
			Items.RAW_IRON,
			Items.RAW_IRON_BLOCK,
			Items.IRON_INGOT,
			Items.IRON_BLOCK,
			Items.IRON_NUGGET,

			Items.DIAMOND_ORE,
			Items.DEEPSLATE_DIAMOND_ORE,
			Items.DIAMOND,
			Items.DIAMOND_BLOCK,

			Items.NETHERITE_SCRAP,
			Items.NETHERITE_INGOT,
			Items.NETHERITE_BLOCK,
			Items.ANCIENT_DEBRIS,

			Items.EMERALD_ORE,
			Items.DEEPSLATE_EMERALD_ORE,
			Items.EMERALD,
			Items.EMERALD_BLOCK
	);

	@Override
	public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
		if (!(entity instanceof Player player)) {
			return true;
		}

		if (player.level().isClientSide()) {
			return true;
		}

		List<Integer> valuableSlots = new ArrayList<>();
		for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
			ItemStack stack = player.getInventory().getItem(i);
			if (!stack.isEmpty() && VALUABLE_ITEMS.contains(stack.getItem())) {
				valuableSlots.add(i);
			}
		}

		if (!valuableSlots.isEmpty()) {
			int randomIndex = player.getRandom().nextInt(valuableSlots.size());
			int slotToDrop = valuableSlots.get(randomIndex);

			ItemStack stackToDrop = player.getInventory().getItem(slotToDrop);
			ItemStack droppedStack = stackToDrop.split(1);

			if (stackToDrop.isEmpty()) {
				player.getInventory().setItem(slotToDrop, ItemStack.EMPTY);
			}

			ItemEntity itemEntity = new ItemEntity(
					player.level(),
					player.getX(),
					player.getY(),
					player.getZ(),
					droppedStack
			);

			itemEntity.setDefaultPickUpDelay();
			player.level().addFreshEntity(itemEntity);
		}

		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
		return tickCount % 20 == 0;
	}
}
