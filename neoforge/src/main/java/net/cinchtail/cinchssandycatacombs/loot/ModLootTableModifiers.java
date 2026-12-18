package net.cinchtail.cinchssandycatacombs.loot;

import net.cinchtail.cinchssandycatacombs.config.ModConfigs;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@EventBusSubscriber
public class ModLootTableModifiers {

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {

        var key = event.getKey();

        if (ModConfigs.enableHuskSandDrops || ModConfigs.configMissing) {
            if (key.equals(EntityTypes.HUSK.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 4.0F)))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                event.getRegistries(), UniformGenerator.between(0.5F, 1.0F))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableParchedSandDrops || ModConfigs.configMissing) {
            if (key.equals(EntityTypes.PARCHED.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 4.0F)))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                event.getRegistries(), UniformGenerator.between(0.5F, 1.0F))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableCamelHuskSandDrops || ModConfigs.configMissing) {
            if (key.equals(EntityTypes.CAMEL_HUSK.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 8.0F)))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                event.getRegistries(), UniformGenerator.between(0.4F, 0.8F))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableStraySnowBallDrops && !ModConfigs.configMissing) {
            if (key.equals(EntityTypes.STRAY.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(Items.SNOWBALL)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                event.getRegistries(), UniformGenerator.between(0.4F, 0.8F))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableBoggedMossBlockDrops && !ModConfigs.configMissing) {
            if (key.equals(EntityTypes.BOGGED.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(Items.MOSS_BLOCK)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                event.getRegistries(), UniformGenerator.between(0.4F, 0.8F))))
                                .build()
                );
            }
        }
    }
}