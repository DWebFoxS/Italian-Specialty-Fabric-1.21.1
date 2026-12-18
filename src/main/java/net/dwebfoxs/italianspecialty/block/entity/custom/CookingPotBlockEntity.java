package net.dwebfoxs.italianspecialty.block.entity.custom;

import net.dwebfoxs.italianspecialty.block.custom.CookingPotBlock;
import net.dwebfoxs.italianspecialty.block.entity.ImplementedInventory;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.recipe.CookingPotRecipe;
import net.dwebfoxs.italianspecialty.recipe.CookingPotRecipeInput;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.dwebfoxs.italianspecialty.screen.custom.CookingPotScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CookingPotBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory<BlockPos>, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(8, ItemStack.EMPTY);

    private static final int INPUT_SLOT0 = 0;
    private static final int INPUT_SLOT5 = 5;
    private static final int INPUT_SLOT_EXTRA = 6;
    private static final int OUTPUT_SLOT = 7;

    protected final PropertyDelegate propertyDelegate;
    private int cookTime = 0;
    private int maxcookTime = 200;
    private boolean canCook = false;

    public void setCanCook(boolean value) {
        this.canCook = value;
        markDirty();
    }

    public CookingPotBlockEntity(BlockPos pos, BlockState state) {
        super(ItaSpBlockEntities.COOKING_POT_BE, pos, state);
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> CookingPotBlockEntity.this.cookTime;
                    case 1 -> CookingPotBlockEntity.this.maxcookTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> CookingPotBlockEntity.this.cookTime = value;
                    case 1 -> CookingPotBlockEntity.this.maxcookTime = value;
                }
            }

            @Override
            public int size() {
                return 2;
            }
        };
    }

    private boolean hasHeat(World world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.down());
        return below.isIn(BlockTags.CAMPFIRES) && below.get(CampfireBlock.LIT);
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
        return Text.translatable("block.italianspecialty.cooking_pot");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new CookingPotScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, inventory, registryLookup);
        nbt.putInt("cooking_pot.progress", cookTime);
        nbt.putInt("cooking_pot.max_progress", maxcookTime);
        nbt.putBoolean("CanCook", canCook);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.readNbt(nbt, inventory, registryLookup);
        cookTime = nbt.getInt("cooking_pot.progress");
        maxcookTime = nbt.getInt("cooking_pot.max_progress");
        canCook = nbt.getBoolean("CanCook");
        super.readNbt(nbt, registryLookup);
    }

    public void tick(World world, BlockPos pos, BlockState state) {
        if (state.get(CookingPotBlock.CAN_COOK) && hasRecipe() && hasHeat(world, pos)) {
            increaseCraftingProgress();
            markDirty(world, pos, state);
            if (hasCraftingFinished()) {
                craftItem();
                resetProgress();
            }
        } else if (cookTime != 0) {
            resetProgress();
            markDirty(world, pos, state);
        }
    }

    private void resetProgress() {
        this.cookTime = 0;
        this.maxcookTime = 200;
    }

    private void craftItem() {
        Optional<RecipeEntry<CookingPotRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return;

        CookingPotRecipe r = recipe.get().value();
        ItemStack output = r.output().copy();

        for (int i = INPUT_SLOT0; i <= INPUT_SLOT5; i++) {
            if (!getStack(i).isEmpty()) removeStack(i, 1);
        }
        if (r.container().isPresent()) removeStack(INPUT_SLOT_EXTRA, 1);

        ItemStack current = getStack(OUTPUT_SLOT);
        if (current.isEmpty()) setStack(OUTPUT_SLOT, output);
        else current.increment(output.getCount());
    }

    private boolean hasCraftingFinished() {
        return this.cookTime >= this.maxcookTime;
    }

    private void increaseCraftingProgress() {
        this.cookTime++;
    }

    private boolean hasRecipe() {
        if (!canCook) return false;

        Optional<RecipeEntry<CookingPotRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return false;

        ItemStack output = recipe.get().value().output();
        return canInsertAmountIntoOutputSlot(output) && canInsertItemIntoOutputSlot(output);
    }

    private Optional<RecipeEntry<CookingPotRecipe>> getCurrentRecipe() {
        World world = this.getWorld();
        if (world == null) return Optional.empty();

        List<ItemStack> inputs = new ArrayList<>();
        for (int i = INPUT_SLOT0; i <= INPUT_SLOT5; i++) inputs.add(inventory.get(i));

        return world.getRecipeManager().getFirstMatch(
                ItaSpRecipes.COOKING_POT_TYPE,
                new CookingPotRecipeInput(inputs, inventory.get(INPUT_SLOT_EXTRA)),
                world);
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        return this.getStack(OUTPUT_SLOT).isEmpty() || this.getStack(OUTPUT_SLOT).getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(ItemStack output) {
        ItemStack current = getStack(OUTPUT_SLOT);
        int maxCount = current.isEmpty() ? output.getMaxCount() : current.getMaxCount();
        return maxCount >= current.getCount() + output.getCount();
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