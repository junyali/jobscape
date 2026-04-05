package io.github.junyali.jobscape.datagen.loot;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.potion.JobScapePotions;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class JobScapeChestLoot implements LootTableSubProvider {
	private final HolderLookup.Provider lookupProvider;

	public JobScapeChestLoot(HolderLookup.Provider lookupProvider) {
		this.lookupProvider = lookupProvider;
	}

	public static final ResourceKey<LootTable> OFFICE_SMALL_CHEST = ResourceKey.create(
			Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "chests/office_small")
	);

	public static final ResourceKey<LootTable> OFFICE_COMMON_CHEST = ResourceKey.create(
			Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "chests/office_common")
	);


	public static final ResourceKey<LootTable> OFFICE_RARE_CHEST = ResourceKey.create(
			Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "chests/office_rare")
	);

	public static final ResourceKey<LootTable> OFFICE_EXECUTIVE_CHEST = ResourceKey.create(
			Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "chests/office_executive")
	);

	@Override
	public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
		output.accept(OFFICE_SMALL_CHEST, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(1, 3))
						.add(LootItem.lootTableItem(Items.PAPER).setWeight(30).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 5))))
						.add(LootItem.lootTableItem(Items.BOOK).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
						.add(LootItem.lootTableItem(Items.BREAD).setWeight(25))
						.add(LootItem.lootTableItem(Items.COAL).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(10))
				)
				.withPool(LootPool.lootPool()
						.setRolls(ConstantValue.exactly(1))
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(Potions.WATER))
								.setWeight(70)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(1)))
								.setWeight(30)
						)
				)
		);

		output.accept(OFFICE_COMMON_CHEST, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(2, 5))
						.add(LootItem.lootTableItem(Items.PAPER).setWeight(25).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 8))))
						.add(LootItem.lootTableItem(Items.BOOK).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.WRITABLE_BOOK).setWeight(10))
						.add(LootItem.lootTableItem(Items.BREAD).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.COOKIE).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))))
						.add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(8))
						.add(LootItem.lootTableItem(Items.EMERALD).setWeight(5))
				)
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(1, 2))
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(Potions.WATER))
								.setWeight(40)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.getFirst()))
								.setWeight(50)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(1)))
								.apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
								.setWeight(10)
						)
				)
		);

		output.accept(OFFICE_RARE_CHEST, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(3, 6))
						.add(LootItem.lootTableItem(Items.BOOK).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
						.add(LootItem.lootTableItem(Items.WRITABLE_BOOK).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(lookupProvider)))
						.add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(8))
						.add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))))
						.add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.EMERALD).setWeight(12).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.DIAMOND).setWeight(5))
				)
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(1, 3))
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(1)))
								.setWeight(40)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(2)))
								.setWeight(50)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(3)))
								.setWeight(10)
						)
				)
		);

		output.accept(OFFICE_EXECUTIVE_CHEST, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(4, 8))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK).setWeight(20).apply(EnchantRandomlyFunction.randomApplicableEnchantment(lookupProvider)))
						.add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
						.add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE).setWeight(5))
						.add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
						.add(LootItem.lootTableItem(Items.EMERALD).setWeight(18).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))))
						.add(LootItem.lootTableItem(Items.DIAMOND).setWeight(12).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
						.add(LootItem.lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 7))))
						.add(LootItem.lootTableItem(Items.NAME_TAG).setWeight(8))
				)
				.withPool(LootPool.lootPool()
						.setRolls(UniformGenerator.between(2, 4))
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(2)))
								.setWeight(40)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(3)))
								.setWeight(50)
						)
						.add(LootItem.lootTableItem(Items.POTION)
								.apply(SetPotionFunction.setPotion(JobScapePotions.COFFEE_VARIANTS.get(4)))
								.setWeight(10)
						)
				)
		);
	}
}
