package net.wetnoodle.bonedog.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.variant.VariantUtils;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.wetnoodle.bonedog.registry.BDWolfVariants;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(BrushableBlockEntity.class)
public abstract class BrushableBlockEntityMixin extends BlockEntity {
    @Shadow
    private ItemStack item;

    @Shadow
    private @Nullable Direction hitDirection;

    public BrushableBlockEntityMixin(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }

    @Inject(method = "dropContent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/ItemEntity;<init>(Lnet/minecraft/world/level/Level;DDDLnet/minecraft/world/item/ItemStack;)V", shift = At.Shift.BEFORE), cancellable = true)
    private void spawnSkeletonWolf(ServerLevel serverLevel, LivingEntity livingEntity, ItemStack itemStack, CallbackInfo ci) {
        if (isSkeletonDog(this.item)) {
            Wolf wolf = EntityType.WOLF.create(serverLevel, EntitySpawnReason.DISPENSER);
            assert wolf != null;
            wolf.setVariant(VariantUtils.getDefaultOrAny(serverLevel.registryAccess(), BDWolfVariants.SKELETON));

            wolf.setPos(getSpawnPos());
            serverLevel.addFreshEntity(wolf);
            this.item = ItemStack.EMPTY;
            ci.cancel();
        }
    }

    @Unique
    private Vec3 getSpawnPos() {
        double d = EntityType.WOLF.getWidth();
        double e = 1.0 - d;
        double f = d / 2.0;
        Direction direction = Objects.requireNonNullElse(this.hitDirection, Direction.UP);
        BlockPos blockPos = this.worldPosition.relative(direction, 1);
        double x = blockPos.getX() + 0.5 * e + f;
        double y = blockPos.getY() + 0.5 + EntityType.WOLF.getHeight() / 2.0F;
        double z = blockPos.getZ() + 0.5 * e + f;
        return new Vec3(x, y, z);
    }

    @Unique
    private boolean isSkeletonDog(ItemStack item) {
        return item.is(Items.GUNPOWDER);
    }
}
