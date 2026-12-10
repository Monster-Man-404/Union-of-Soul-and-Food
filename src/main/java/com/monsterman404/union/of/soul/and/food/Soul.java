package com.monsterman404.union.of.soul.and.food;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@EventBusSubscriber(modid = UnionofSoulandFood.MOD_ID)
public class Soul {

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent livingdropsevent) {
        LivingEntity entity = livingdropsevent.getEntity();

        if (!entity.level().isClientSide()) {
            ItemStack soulStack = new ItemStack(UnionofSoulandFoodItem.SOUL.get(), 1);

            ItemEntity drop = new ItemEntity(
                    entity.level(),
                    entity.getX(),
                    entity.getY(),
                    entity.getZ(),
                    soulStack
            );

            livingdropsevent.getDrops().add(drop);
        }
    }
}
