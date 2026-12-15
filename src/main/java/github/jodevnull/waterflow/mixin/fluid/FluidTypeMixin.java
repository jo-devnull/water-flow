package github.jodevnull.waterflow.mixin.fluid;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import github.jodevnull.waterflow.core.fluid.FluidUtils;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.fluids.FluidType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = FluidType.class, remap = false)
public class FluidTypeMixin
{
    @ModifyReturnValue(method = "getBlockPathType", at = @At("RETURN"))
    private BlockPathTypes onBlockPathType(BlockPathTypes original, @Local(argsOnly = true) FluidState fluidState) {
        if ((Object) this == ForgeMod.WATER_TYPE.get()) {
            if (FluidUtils.isPuddle(fluidState)) {
                return BlockPathTypes.WALKABLE;
            }
        }

        return original;
    }
}
