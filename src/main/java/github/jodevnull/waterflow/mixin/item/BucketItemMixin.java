package github.jodevnull.waterflow.mixin.item;

import de.leximon.fluidlogged.Fluidlogged;
import de.leximon.fluidlogged.mixin.extensions.LevelExtension;
import github.jodevnull.waterflow.config.Config;
import github.jodevnull.waterflow.core.api.IWaterSystem;
import github.jodevnull.waterflow.core.fluid.FluidProperty;
import github.jodevnull.waterflow.core.fluid.FluidUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import static github.jodevnull.waterflow.core.fluid.FluidProperty.TIME;

@Mixin(BucketItem.class)
public class BucketItemMixin
{
    @Redirect(method = "emptyContents(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/BlockHitResult;Lnet/minecraft/world/item/ItemStack;)Z",
    at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    private boolean atSetBlock(Level level, BlockPos pPos, BlockState pNewState, int pFlags) {
        if (pNewState.is(Blocks.WATER)) {
            if (!level.isClientSide() && Config.isEnabled(level)) {
                final var system = IWaterSystem.get((ServerLevel) level).orElseThrow();
                final int water = system.getWaterLevel(pPos);

                if (water > 0) {
                    system.addWater(pPos, 8);
                    return true;
                }
            }
        }

        return level.setBlock(pPos, pNewState.trySetValue(TIME, pNewState.is(Blocks.LAVA) ? 8 : Config.getEvaporationTime()), pFlags);
    }

    @Redirect(method = "emptyContents(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/BlockHitResult;Lnet/minecraft/world/item/ItemStack;)Z", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/LiquidBlockContainer;placeLiquid(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/material/FluidState;)Z"))
    private boolean atPlaceLiquid(LiquidBlockContainer instance, LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (FluidUtils.isWater(fluidState)) {
            ((LevelExtension) level).setFluid(pos,
                fluidState.trySetValue(FluidProperty.TIME, Config.getEvaporationTime()),
                Block.UPDATE_IMMEDIATE   |
                Block.UPDATE_CLIENTS     |
                Block.UPDATE_KNOWN_SHAPE |
                Fluidlogged.UPDATE_SCHEDULE_FLUID_TICK
            );

            if (state.hasProperty(BlockStateProperties.WATERLOGGED) && !state.getValue(BlockStateProperties.WATERLOGGED)) {
                level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true),
                    Block.UPDATE_IMMEDIATE   |
                    Block.UPDATE_CLIENTS     |
                    Block.UPDATE_KNOWN_SHAPE
                );
            }
        } else {
            instance.placeLiquid(level, pos, state, fluidState);
        }

        return true;
    }
}
