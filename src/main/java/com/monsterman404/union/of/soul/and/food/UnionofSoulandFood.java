package com.monsterman404.union.of.soul.and.food;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(UnionofSoulandFood.MOD_ID)
public class UnionofSoulandFood {
    public static final String MOD_ID = "unionofsoulandfood";
    public UnionofSoulandFood(IEventBus unionofsoulandfooditem){
        UnionofSoulandFoodItem.ITEMS.register(unionofsoulandfooditem);
        CreativeTab.register(unionofsoulandfooditem);
    }
}