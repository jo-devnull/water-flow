package de.leximon.fluidlogged.mixin.classes.forge.compat_rubidium;

import com.llamalad7.mixinextras.sugar.Local;
import de.leximon.fluidlogged.mixin.extensions.compat_sodium.WorldSliceExtension;
import me.jellysquid.mods.sodium.client.world.WorldSlice;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "me/jellysquid/mods/sodium/client/render/chunk/compile/tasks/ChunkBuilderMeshingTask")
public class ChunkBuilderMeshingTaskMixin
{
    @Redirect(method = "execute(Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lme/jellysquid/mods/sodium/client/util/task/CancellationToken;)Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getFluidState()Lnet/minecraft/world/level/material/FluidState;"))
    private FluidState redirectCaptureFluidStateForge(
        BlockState instance,
        @Local(name = "x") int x,
        @Local(name = "y") int y,
        @Local(name = "z") int z,
        @Local(name = "slice") WorldSlice slice
    ) {
        return ((WorldSliceExtension) (Object) slice).fluidlogged$getFluidState(x, y, z);
    }
}
