package net.dwebfoxs.italianspecialty.block.entity.custom;

import net.dwebfoxs.italianspecialty.block.custom.WoodFiredOvenBlock;
import net.dwebfoxs.italianspecialty.block.entity.ImplementedInventory;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.dwebfoxs.italianspecialty.recipe.WoodFiredOvenRecipe;
import net.dwebfoxs.italianspecialty.recipe.WoodFiredOvenRecipeInput;
import net.dwebfoxs.italianspecialty.screen.custom.WoodFiredOvenScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class WoodFiredOvenBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory<BlockPos>, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(3, ItemStack.EMPTY);

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    private static final int FUEL_SLOT = 2;

    protected final PropertyDelegate propertyDelegate;
    private int cookTime = 0;
    private int maxCookTime = 2400; // 2400 --> 2 minutes
    private int fuelTime = 0;
    private int maxFuelTime = 0;

    public WoodFiredOvenBlockEntity(BlockPos pos, BlockState state) {
        super(ItaSpBlockEntities.WOOD_FIRED_OVEN_BE, pos, state);
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> cookTime;
                    case 1 -> maxCookTime;
                    case 2 -> fuelTime;
                    case 3 -> maxFuelTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> cookTime = value;
                    case 1 -> maxCookTime = value;
                    case 2 -> fuelTime = value;
                    case 3 -> maxFuelTime = value;
                }
            }

            @Override
            public int size() {
                return 4;
            }
        };
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayerEntity player) {
        return this.pos;
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.italianspecialty.wood_fired_oven");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new WoodFiredOvenScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, inventory, registryLookup);
        nbt.putInt("CookTime", cookTime);
        nbt.putInt("MaxCookTime", maxCookTime);
        nbt.putInt("FuelTime", fuelTime);
        nbt.putInt("MaxFuelTime", maxFuelTime);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.readNbt(nbt, inventory, registryLookup);
        cookTime = nbt.getInt("CookTime");
        maxCookTime = nbt.getInt("MaxCookTime");
        fuelTime = nbt.getInt("FuelTime");
        maxFuelTime = nbt.getInt("MaxFuelTime");
        super.readNbt(nbt, registryLookup);
    }

    public void tick(World world, BlockPos pos, BlockState state) {
        boolean wasLit = state.get(WoodFiredOvenBlock.LIT);
        boolean isLit = false;

        if (fuelTime > 0) {
            fuelTime--;
            isLit = true;
        }

        if (hasRecipe()) {
            if (fuelTime <= 0 && hasFuel()) {
                int burn = getFuelBurnTime(getStack(FUEL_SLOT));
                if (burn > 0) {
                    fuelTime = burn;
                    maxFuelTime = burn;
                    getStack(FUEL_SLOT).decrement(1);
                    isLit = true;
                    markDirty(world, pos, state);
                }
            }
            if (fuelTime > 0) {
                increaseCraftingProgress();
                isLit = true;
                markDirty(world, pos, state);

                if (hasCraftingFinished()) {
                    craftItem();
                    resetProgress();
                }
            } else {
                cookTime = 0;
            }
        } else {
            resetProgress();
        }

        if (wasLit != isLit) {
            world.setBlockState(pos, state.with(WoodFiredOvenBlock.LIT, isLit), Block.NOTIFY_ALL);
        }
    }

    private void resetProgress() {
        this.cookTime = 0;
        this.maxCookTime = 2400;
    }

    private void craftItem() {
        Optional<RecipeEntry<WoodFiredOvenRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return;

        ItemStack output = recipe.get().value().output();
        this.removeStack(INPUT_SLOT, 1);
        this.setStack(OUTPUT_SLOT, new ItemStack(output.getItem(), this.getStack(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    private boolean hasCraftingFinished() {
        return this.cookTime >= this.maxCookTime;
    }

    private void increaseCraftingProgress() {
        this.cookTime++;
    }

    private boolean hasRecipe() {
        Optional<RecipeEntry<WoodFiredOvenRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return false;

        ItemStack output = recipe.get().value().output();
        return canInsertAmountIntoOutputSlot(output.getCount()) && canInsertItemIntoOutputSlot(output);
    }

    private Optional<RecipeEntry<WoodFiredOvenRecipe>> getCurrentRecipe() {
        return this.getWorld().getRecipeManager()
                .getFirstMatch(ItaSpRecipes.WOOD_FIRED_OVEN_TYPE, new WoodFiredOvenRecipeInput(inventory.get(INPUT_SLOT)), this.getWorld());
    }

    private boolean hasFuel() {
        return getFuelBurnTime(getStack(FUEL_SLOT)) > 0;
    }

    private int getFuelBurnTime(ItemStack stack) {
        if (stack.isEmpty()) return 0;
        if (stack.isIn(ItemTags.LOGS)) {
            return 300;
        }
        return 0;
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        return this.getStack(OUTPUT_SLOT).isEmpty() || this.getStack(OUTPUT_SLOT).getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        int maxCount = this.getStack(OUTPUT_SLOT).isEmpty() ? 64 : this.getStack(OUTPUT_SLOT).getMaxCount();
        int currentCount = this.getStack(OUTPUT_SLOT).getCount();
        return maxCount >= currentCount + count;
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
}
