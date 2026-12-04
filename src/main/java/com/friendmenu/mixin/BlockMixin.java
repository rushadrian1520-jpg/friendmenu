package com.friendmenu.mixin;

import com.friendmenu.FriendMenuClient;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
    // When X-Ray is on: draw every face of ores, hide faces of everything else.
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private static void friendmenu$xray(BlockState state, BlockState other, Direction side,
                                        CallbackInfoReturnable<Boolean> cir) {
        if (FriendMenuClient.xray) {
            cir.setReturnValue(FriendMenuClient.isXrayBlock(state.getBlock()));
        }
    }
}
