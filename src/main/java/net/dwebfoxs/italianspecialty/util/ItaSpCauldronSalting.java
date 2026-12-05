package net.dwebfoxs.italianspecialty.util;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeveledCauldronBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.BlockPos;

import java.util.List;

public class ItaSpCauldronSalting {
    public static void registerCauldronSalting() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (world.getTime() % 10 != 0) return;

            List<? extends ItemEntity> abomasums = world.getEntitiesByType(EntityType.ITEM,
                    e -> e.isAlive()
                            && e.getStack().isOf(ItaSpItems.ABOMASUM)
                            && world.getBlockState(e.getBlockPos()).isOf(Blocks.WATER_CAULDRON));

            for (ItemEntity abomasum : abomasums) {
                BlockPos pos = abomasum.getBlockPos();

                List<? extends ItemEntity> salts = world.getEntitiesByType(EntityType.ITEM, new Box(pos),
                        e -> e.isAlive() && e.getStack().isOf(ItaSpItems.SALT));
                if (salts.isEmpty()) continue;

                ItemEntity salt = salts.get(0);
                salt.getStack().decrement(1);
                if (salt.getStack().isEmpty()) salt.discard();

                abomasum.getStack().decrement(1);
                if (abomasum.getStack().isEmpty()) abomasum.discard();

                ItemEntity result = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        new ItemStack(ItaSpBlocks.SALTED_ABOMASUM.asItem()));
                world.spawnEntity(result);

                LeveledCauldronBlock.decrementFluidLevel(world.getBlockState(pos), world, pos);
            }
        });
    }
}