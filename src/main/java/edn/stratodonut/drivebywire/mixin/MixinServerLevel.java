package edn.stratodonut.drivebywire.mixin;

import edn.stratodonut.drivebywire.ServerEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.EnumSet;

@Mixin(ServerLevel.class)
public class MixinServerLevel {
    @Inject(method = "updateNeighborsAt", at = @At("HEAD"))
    private void drivebywire$onUpdateNeighbors(BlockPos pos, Block block, CallbackInfo ci) {
        ServerEvents.onNeighborNotify((ServerLevel) (Object) this, pos, EnumSet.allOf(Direction.class));
    }
}
