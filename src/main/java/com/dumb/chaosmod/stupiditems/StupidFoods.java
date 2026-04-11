package com.dumb.chaosmod.stupiditems;

import com.dumb.chaosmod.ChaosMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class StupidFoods {
    // Register the Items under the MODID, this allows for adding attributes and telling minecraft to also add the items
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ChaosMod.MODID);

    public static final FoodProperties CRACKERS_PROPERTIES = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.5f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.LUCK, 1000, 1, false, false, true), 0.5f)
            .build();

    // register the cracker item
    public static final DeferredItem<Item> CRACKERS = ITEMS.register("crackers", () -> {
        return new Item(
                new Item.Properties().food(CRACKERS_PROPERTIES)
        );
    });

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
