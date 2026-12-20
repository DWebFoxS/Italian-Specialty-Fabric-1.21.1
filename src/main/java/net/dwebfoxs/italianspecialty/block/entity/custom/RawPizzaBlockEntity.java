package net.dwebfoxs.italianspecialty.block.entity.custom;

import net.dwebfoxs.italianspecialty.block.custom.RawPizzaBlock;
import net.dwebfoxs.italianspecialty.block.entity.ImplementedInventory;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.screen.custom.RawPizzaScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;

public class RawPizzaBlockEntity extends BlockEntity implements ImplementedInventory, ExtendedScreenHandlerFactory<BlockPos> {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);

    public RawPizzaBlockEntity(BlockPos pos, BlockState state) {
        super(ItaSpBlockEntities.RAW_PIZZA_BE, pos, state);
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, inventory, registryLookup);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Collections.fill(inventory, ItemStack.EMPTY);
        Inventories.readNbt(nbt, inventory, registryLookup);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayerEntity player) {
        return this.pos;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.italianspecialty.raw_pizza");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new RawPizzaScreenHandler(syncId, playerInventory, this);
    }


    @Nullable
    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }

    @Override
    protected void addComponents(ComponentMap.Builder componentMapBuilder) {
        super.addComponents(componentMapBuilder);
        if (!isEmpty()) {
            componentMapBuilder.add(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks(inventory));
        }
    }

    @Override
    protected void readComponents(BlockEntity.ComponentsAccess components) {
        super.readComponents(components);
        components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT).copyTo(inventory);
    }

    @Override
    public boolean isValid(int slot, ItemStack stack) {
        boolean sauce = stack.isOf(ItaSpItems.TOMATO_SAUCE);
        return slot == 8 ? sauce : !sauce;
    }

    public boolean tryInsertOne(ItemStack stack) {
        for (int i = 0; i < size(); i++) {
            if (getStack(i).isEmpty() && isValid(i, stack)) {
                setStack(i, stack.copyWithCount(1));
                return true;
            }
        }
        return false;
    }

    @Override
    public void markDirty() {
        super.markDirty();
        if (world != null && !world.isClient) {
            BlockState state = getCachedState();
            boolean hasSauce = !getStack(8).isEmpty();
            if (state.contains(RawPizzaBlock.SAUCE) && state.get(RawPizzaBlock.SAUCE) != hasSauce) {
                world.setBlockState(pos, state.with(RawPizzaBlock.SAUCE, hasSauce), Block.NOTIFY_ALL);
            }
        }
    }
}