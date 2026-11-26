package github.jodevnull.waterflow.mixin.item;

import de.leximon.fluidlogged.Fluidlogged;
import de.leximon.fluidlogged.mixin.extensions.LevelExtension;
import github.jodevnull.waterflow.core.api.IWaterSystem;
import github.jodevnull.waterflow.core.api.block.IWaterFlowBlock;
import github.jodevnull.waterflow.core.fluid.FluidUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin
{
    @Shadow
    protected abstract boolean placeBlock(BlockPlaceContext pContext, BlockState pState);

    @Redirect(method = "place", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;placeBlock(Lnet/minecraft/world/item/context/BlockPlaceContext;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean spreadWaterIfPossible(BlockItem instance, BlockPlaceContext context, BlockState blockState) {
        final Level level = context.getLevel();
        final BlockPos pos = context.getClickedPos();
        final FluidState fluidState = FluidUtils.getFluidState(level, pos);
        final float offset = IWaterFlowBlock.getFluidOffset(blockState);
        final boolean fluidloggable = Fluidlogged.isFluidloggable(blockState);

        final BlockState toReplace = level.getBlockState(pos);

        if (!toReplace.isAir() && !(toReplace.getBlock() instanceof LiquidBlock)) {
            level.destroyBlock(pos, true);
        }

        if (placeBlock(context, blockState)) {
            if (FluidUtils.isNaturalWater(fluidState))
                return true;

            if (!fluidState.isEmpty()) {
                if (fluidloggable && offset == 0) {
                    ((LevelExtension) level).setFluid(pos, fluidState, 131);
                } else if (!level.isClientSide()) {
                    if (!blockState.is(Blocks.SPONGE)) {
                        IWaterSystem.spread((ServerLevel) level, pos, fluidState.getAmount());
                    }
                }
            }

            if (level instanceof ServerLevel world) {
                IWaterSystem.get(world).ifPresent(system -> system.getFlowMap().updateFlowAt(pos));
            }

            return true;
        }

        else {
            return false;
        }
    }
}
