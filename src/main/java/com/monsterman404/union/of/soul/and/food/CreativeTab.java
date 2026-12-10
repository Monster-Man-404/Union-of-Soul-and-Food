package com.monsterman404.union.of.soul.and.food;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UnionofSoulandFood.MOD_ID);

    public static final Supplier<CreativeModeTab> UNION_TAB = CREATIVE_MODE_TABS.register("union_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + UnionofSoulandFood.MOD_ID + ".union_tab"))
            .icon(() -> new ItemStack(UnionofSoulandFoodItem.SOUL.get()))
            .displayItems((params, output) -> {
                output.accept(UnionofSoulandFoodItem.SOUL.get());
                output.accept(UnionofSoulandFoodItem.PURIFIED_SOUL.get());
                output.accept(UnionofSoulandFoodItem.SOUL_SOUP.get());
                output.accept(UnionofSoulandFoodItem.ENCHANTED_SOUL_SOUP.get());
                output.accept(UnionofSoulandFoodItem.LCE_OF_THE_SOUL.get());
            })
            .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
