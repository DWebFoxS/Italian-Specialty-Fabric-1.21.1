package net.dwebfoxs.italianspecialty.block.entity.custom;

import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.block.custom.FryingPanBlock;
import net.dwebfoxs.italianspecialty.block.entity.ImplementedInventory;
import net.dwebfoxs.italianspecialty.block.entity.ItaSpBlockEntities;
import net.dwebfoxs.italianspecialty.recipe.FryingPanRecipe;
import net.dwebfoxs.italianspecialty.recipe.FryingPanRecipeInput;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class FryingPanBlockEntity extends BlockEntity implements ImplementedInventory {
    private static final int INPUT_SLOT = 0;
    private static final int COOK_TIME = 100;
    private static final int MAX_OIL_TIME = 8000;

    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(1, ItemStack.EMPTY);
    private int cookTime = 0;
    private boolean hasOil = false;
    private int oilCookTime = 0;

    private int damage = 0;

    public FryingPanBlockEntity(BlockPos pos, BlockState state) {
        super(ItaSpBlockEntities.FRYING_PAN_BE, pos, state);
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    public boolean hasOil() {
        return hasOil && oilCookTime > 0;
    }

    public static void tick(World world, BlockPos pos, BlockState state, FryingPanBlockEntity pan) {
        if (world.isClient) return;

        boolean canProcess = !pan.getStack(INPUT_SLOT).isEmpty()
                && pan.hasOil()
                && pan.hasHeat(world, pos)
                && pan.getCurrentRecipe().isPresent();

        if (!canProcess) {
            if (pan.cookTime != 0) {
                pan.cookTime = 0;
                pan.saveOnly();
            }
            return;
        }

        pan.cookTime++;
        pan.oilCookTime--;

        if (pan.oilCookTime <= 0) {
            pan.oilCookTime = 0;
            pan.hasOil = false;
            pan.updateOilState();
            pan.markDirty();
        }

        if (pan.cookTime >= COOK_TIME) {
            pan.cookTime = 0;
            pan.cookAndEject(world, pos, state);
        }
        pan.saveOnly();
    }

    private void cookAndEject(World world, BlockPos pos, BlockState state) {
        Optional<RecipeEntry<FryingPanRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return;

        ItemStack input = getStack(INPUT_SLOT);
        ItemStack result = recipe.get().value().craft(new FryingPanRecipeInput(input), world.getRegistryManager());

        input.decrement(1);
        if (input.isEmpty()) setStack(INPUT_SLOT, ItemStack.EMPTY);

        Direction facing = state.get(FryingPanBlock.FACING);
        Vec3d ejectPos = Vec3d.ofCenter(pos).add(Vec3d.of(facing.getVector()).multiply(0.55));

        ItemEntity itemEntity = new ItemEntity(world, ejectPos.x, ejectPos.y + 0.18, ejectPos.z, result);
        itemEntity.setVelocity(facing.getOffsetX() * 0.13, 0.22, facing.getOffsetZ() * 0.13);
        world.spawnEntity(itemEntity);

        world.playSound(null, pos, SoundEvents.BLOCK_LAVA_POP, SoundCategory.BLOCKS, 1f, 1.2f);
        markDirty();
        world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
    }

    private boolean hasHeat(World world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.down());
        return below.isIn(BlockTags.CAMPFIRES) && below.get(CampfireBlock.LIT);
    }


    private Optional<RecipeEntry<FryingPanRecipe>> findRecipe(World w, ItemStack stack) {
        if (stack.isEmpty()) return Optional.empty();
        return w.getRecipeManager().getFirstMatch(
                ItaSpRecipes.FRYING_PAN_TYPE, new FryingPanRecipeInput(stack), w);
    }

    private Optional<RecipeEntry<FryingPanRecipe>> getCurrentRecipe() {
        return world == null ? Optional.empty() : findRecipe(world, getStack(INPUT_SLOT));
    }

    public boolean canAccept(ItemStack stack, World w) {
        if (findRecipe(w, stack).isEmpty()) return false;
        ItemStack inPan = getStack(INPUT_SLOT);
        return inPan.isEmpty()
                || (ItemStack.areItemsAndComponentsEqual(inPan, stack) && inPan.getCount() < inPan.getMaxCount());
    }

    public int insert(ItemStack stack) {
        ItemStack inPan = getStack(INPUT_SLOT);
        int moved;
        if (inPan.isEmpty()) {
            moved = stack.getCount();
            setStack(INPUT_SLOT, stack.copy());
        } else {
            moved = Math.min(stack.getCount(), inPan.getMaxCount() - inPan.getCount());
            inPan.increment(moved);
        }
        markDirty();
        return moved;
    }

    public ItemStack takeAll() {
        ItemStack taken = getStack(INPUT_SLOT);
        setStack(INPUT_SLOT, ItemStack.EMPTY);
        cookTime = 0;
        markDirty();
        return taken;
    }

    public ItemActionResult tryAddOil(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);
        if (!held.isOf(ItaSpBlocks.OLIVE_OIL_BOTTLE.asItem()) || hasOil) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (world != null && !world.isClient) {
            hasOil = true;
            oilCookTime = MAX_OIL_TIME;
            updateOilState();

            if (!player.isCreative()) {
                held.damage(1, player, LivingEntity.getSlotForHand(hand));
                if (held.isEmpty()) {
                    ItemStack glass = new ItemStack(Items.GLASS_BOTTLE);
                    if (!player.getInventory().insertStack(glass)) player.dropItem(glass, false);
                }
            }
            world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0f, 1.0f);
            markDirty();
        }
        return ItemActionResult.SUCCESS;
    }

    private void updateOilState() {
        if (world == null || world.isClient) return;

        BlockState state = world.getBlockState(pos);
        if (state.contains(FryingPanBlock.OILED) && state.get(FryingPanBlock.OILED) != hasOil) {
            world.setBlockState(pos, state.with(FryingPanBlock.OILED, hasOil), Block.NOTIFY_ALL);
        }
    }

    @Override
    public void markDirty() {
        super.markDirty();
        if (world != null && !world.isClient) {
            world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_ALL);
        }
    }

    private void saveOnly() {
        super.markDirty();
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, inventory, registryLookup);
        nbt.putInt("CookTime", cookTime);
        nbt.putBoolean("HasOil", hasOil);
        nbt.putInt("OilTime", oilCookTime);
        nbt.putInt("Damage", damage);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        inventory.clear();
        Inventories.readNbt(nbt, inventory, registryLookup);
        cookTime = nbt.getInt("CookTime");
        hasOil = nbt.getBoolean("HasOil");
        oilCookTime = nbt.getInt("OilTime");
        damage = nbt.getInt("Damage");
    }

    @Override
    protected void addComponents(ComponentMap.Builder builder) {
        super.addComponents(builder);
        if (damage > 0) {
            builder.add(DataComponentTypes.DAMAGE, damage);
        }
    }

    @Override
    protected void readComponents(BlockEntity.ComponentsAccess components) {
        super.readComponents(components);
        this.damage = components.getOrDefault(DataComponentTypes.DAMAGE, 0);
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