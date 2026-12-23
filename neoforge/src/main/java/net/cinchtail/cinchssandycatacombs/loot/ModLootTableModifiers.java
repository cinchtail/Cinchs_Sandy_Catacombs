package net.cinchtail.cinchssandycatacombs.loot;

import net.cinchtail.cinchssandycatacombs.config.ModConfigs;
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
                        .setRolls(Holder.direct(new ConstantValue(1)))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(Holder.direct(
                                                new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(4))))))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT),
                                                ContextFloatProviders.between(0.5f, 1.0f))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableParchedSandDrops || ModConfigs.configMissing) {
            if (key.equals(EntityTypes.PARCHED.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(Holder.direct(
                                                new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(4))))))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT),
                                                ContextFloatProviders.between(0.5f, 1.0f))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableCamelHuskSandDrops || ModConfigs.configMissing) {
            if (key.equals(EntityTypes.CAMEL_HUSK.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                                .add(LootItem.lootTableItem(Items.SAND)
                                        .apply(SetItemCountFunction.setCount(Holder.direct(
                                                new UniformGenerator(Holder.direct(new ConstantValue(3)), Holder.direct(new ConstantValue(8))))))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT),
                                                ContextFloatProviders.between(0.4f, 0.8f))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableStraySnowBallDrops && !ModConfigs.configMissing) {
            if (key.equals(EntityTypes.STRAY.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                                .add(LootItem.lootTableItem(Items.SNOWBALL)
                                        .apply(SetItemCountFunction.setCount(Holder.direct(
                                                new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(3))))))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT),
                                                ContextFloatProviders.between(0.4f, 0.8f))))
                                .build()
                );
            }
        }

        if (ModConfigs.enableBoggedMossBlockDrops && !ModConfigs.configMissing) {
            if (key.equals(EntityTypes.BOGGED.getDefaultLootTable().orElseThrow())) {
                event.getTable().addPool(LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                                .add(LootItem.lootTableItem(Items.MOSS_BLOCK)
                                        .apply(SetItemCountFunction.setCount(Holder.direct(
                                                new UniformGenerator(Holder.direct(new ConstantValue(1)), Holder.direct(new ConstantValue(3))))))
                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(event.getRegistries().lookupOrThrow(Registries.ENCHANTMENT),
                                                ContextFloatProviders.between(0.4f, 0.8f))))
                                .build()
                );
            }
        }
    }
}