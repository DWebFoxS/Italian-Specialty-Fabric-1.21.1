package net.dwebfoxs.italianspecialty.screen.custom;

import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.screen.ItaSpScreenHandlers;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;

import java.util.function.Predicate;

public class RawPizzaScreenHandler extends ScreenHandler {
    private final Inventory inventory;

    public RawPizzaScreenHandler(int syncId, PlayerInventory playerInventory, BlockPos pos) {
        this(syncId, playerInventory, playerInventory.player.getWorld().getBlockEntity(pos));
    }

    public RawPizzaScreenHandler(int syncId, PlayerInventory playerInventory, BlockEntity blockEntity) {
        super(ItaSpScreenHandlers.RAW_PIZZA_BASE_SCREEN_HANDLER, syncId);
        this.inventory = (Inventory) blockEntity;
        checkSize(inventory, 9);

        Predicate<ItemStack> isSauce = stack -> stack.isOf(ItaSpItems.TOMATO_SAUCE);
        Predicate<ItemStack> notSauce = isSauce.negate();

        int[][] ring = {{80, 14}, {98, 17}, {101, 35}, {98, 53}, {80, 56}, {62, 53}, {59, 35}, {62, 17}};
        for (int i = 0; i < ring.length; i++) {
            this.addSlot(new FilteredSlot(inventory, i, ring[i][0], ring[i][1], notSauce));
        }

        this.addSlot(new FilteredSlot(inventory, 8, 80, 35, isSauce));

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int invSlot) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(invSlot);
        if (slot != null && slot.hasStack()) {
            ItemStack originalStack = slot.getStack();
            newStack = originalStack.copy();
            if (invSlot < this.inventory.size()) {
                if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.insertItem(originalStack, 0, this.inventory.size(), false)) {
                return ItemStack.EMPTY;
            }
            if (originalStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }
        return newStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.inventory.canPlayerUse(player);
    }

    private void addPlayerInventory(PlayerInventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(PlayerInventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}