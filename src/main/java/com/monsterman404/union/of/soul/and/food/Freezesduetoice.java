package com.monsterman404.union.of.soul.and.food;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Freezesduetoice extends Item {
 public final int freezesduetoiceticks;

 public Freezesduetoice(Properties properties, int freezesduetoicetick) {
  super(properties);
  this.freezesduetoiceticks = freezesduetoicetick;
 }

 @Override
 public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
  if (!level.isClientSide) {
   entity.setTicksFrozen(entity.getTicksFrozen() + freezesduetoiceticks);
  }

  ItemStack resultStack = super.finishUsingItem(stack, level, entity);

  if (entity instanceof Player player && player.getAbilities().instabuild) {
   return resultStack;
  }

  ItemStack stickStack = new ItemStack(Items.STICK);

  if (resultStack.isEmpty()) {
   return stickStack;
  }

  if (entity instanceof Player player) {
   if (!player.getInventory().add(stickStack)) {
    player.drop(stickStack, false);
   }
  }

  return resultStack;
 }
}
