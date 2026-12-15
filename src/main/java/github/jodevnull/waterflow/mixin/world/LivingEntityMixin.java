package github.jodevnull.waterflow.mixin.world;

import github.jodevnull.waterflow.core.fluid.FluidUtils;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity
{
    @Unique
    private static final double WF_MIN_FLUID_HEIGHT = 1.0/9.0;

    public LivingEntityMixin(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Redirect(method = "travel", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isInWater()Z", ordinal = 0))
    private boolean redirectIsInWater(LivingEntity instance) {
        final double height = this.getFluidTypeHeight(Fluids.WATER.getFluidType());
        return height > WF_MIN_FLUID_HEIGHT && instance.isInWater();
    }

    @Redirect(method = "travel", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isInFluidType(Lnet/minecraft/world/level/material/FluidState;)Z", ordinal = 0))
    private boolean redirectIsInFluidType(LivingEntity instance, FluidState fluidState) {
        if (FluidUtils.isWater(fluidState) && fluidState.getAmount() == 1) {
            return false;
        } else {
            return instance.isInFluidType(fluidState);
        }
    }
}
