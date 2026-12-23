package net.cinchtail.cinchssandycatacombs.loot;

import net.cinchtail.cinchssandycatacombs.config.ModConfigs;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;

public class ModLootTableModifiers {

    public static void modifyLootTables() {

        if (ModConfigs.enableHuskSandDrops || ModConfigs.configMissing) {
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (key.equals(EntityTypes.HUSK.getDefaultLootTable().get())) {
                    LootPool poolBuilder = LootPool.lootPool().setRolls(Holder.direct(new ConstantValue(1)))
                            .add(LootItem.lootTableItem(Items.SAND)
                                    .apply(SetItemCountFunction.setCount(Holder.direct(
                                            new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(4))))))
                                    .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registries.lookupOrThrow(Registries.ENCHANTMENT),
                                            ContextFloatProviders.between(0.5f, 1.0f))))
                            .build();
                    tableBuilder.pool(poolBuilder);
                }
            });
        }

        if (ModConfigs.enableParchedSandDrops || ModConfigs.configMissing) {
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (key.equals(EntityTypes.PARCHED.getDefaultLootTable().get())) {
                    LootPool poolBuilder = LootPool.lootPool().setRolls(Holder.direct(new ConstantValue(1)))
                            .add(LootItem.lootTableItem(Items.SAND)
                                    .apply(SetItemCountFunction.setCount(Holder.direct(
                                            new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(4))))))
                                    .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registries.lookupOrThrow(Registries.ENCHANTMENT),
                                            ContextFloatProviders.between(0.5f, 1.0f))))
                            .build();
                    tableBuilder.pool(poolBuilder);
                }
            });
        }

        if (ModConfigs.enableCamelHuskSandDrops || ModConfigs.configMissing) {
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (key.equals(EntityTypes.CAMEL_HUSK.getDefaultLootTable().get())) {
                    LootPool poolBuilder = LootPool.lootPool().setRolls(Holder.direct(new ConstantValue(1)))
                            .add(LootItem.lootTableItem(Items.SAND)
                                    .apply(SetItemCountFunction.setCount(Holder.direct(
                                            new UniformGenerator(Holder.direct(new ConstantValue(3)), Holder.direct(new ConstantValue(8))))))
                                    .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registries.lookupOrThrow(Registries.ENCHANTMENT),
                                            ContextFloatProviders.between(0.4f, 0.8f))))
                            .build();
                    tableBuilder.pool(poolBuilder);
                }
            });
        }

        if (ModConfigs.enableStraySnowBallDrops && !ModConfigs.configMissing) {
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (key.equals(EntityTypes.STRAY.getDefaultLootTable().get())) {
                    LootPool poolBuilder = LootPool.lootPool().setRolls(Holder.direct(new ConstantValue(1)))
                            .add(LootItem.lootTableItem(Items.SNOWBALL)
                                    .apply(SetItemCountFunction.setCount(Holder.direct(
                                            new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(3))))))
                                    .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registries.lookupOrThrow(Registries.ENCHANTMENT),
                                            ContextFloatProviders.between(0.4f, 0.8f))))
                            .build();
                    tableBuilder.pool(poolBuilder);
                }
            });
        }

        if (ModConfigs.enableBoggedMossBlockDrops && !ModConfigs.configMissing) {
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (key.equals(EntityTypes.BOGGED.getDefaultLootTable().get())) {
                    LootPool poolBuilder = LootPool.lootPool().setRolls(Holder.direct(new ConstantValue(1)))
                            .add(LootItem.lootTableItem(Items.MOSS_BLOCK)
                                    .apply(SetItemCountFunction.setCount(Holder.direct(
                                            new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(3))))))
                                    .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registries.lookupOrThrow(Registries.ENCHANTMENT),
                                            ContextFloatProviders.between(0.4f, 0.8f))))
                            .build();
                    tableBuilder.pool(poolBuilder);
                }
            });
        }
    }
}