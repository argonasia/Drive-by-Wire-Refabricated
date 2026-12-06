package edn.stratodonut.drivebywire.mixin;

import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SignalGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

@Mixin(SignalGetter.class)
public interface MixinSignalGetter {
    @Inject(method = "getSignal", at = @At("RETURN"), cancellable = true)
    private void drivebywire$getSignal(BlockPos pos, Direction dir, CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof Level level && !level.isClientSide) {
            BlockPos targetPos = pos.relative(dir.getOpposite());
            Ship s = VSGameUtilsKt.getShipObjectManagingPos(level, targetPos);
            if (s instanceof LoadedServerShip ss) {
                int wireSignal = ShipWireNetworkManager.get(ss)
                        .map(m -> m.getSignalAt(targetPos, dir))
                        .orElse(0);
                if (wireSignal > cir.getReturnValue()) {
                    cir.setReturnValue(wireSignal);
                }
            }
        }
    }

    @Inject(method = "getDirectSignal", at = @At("RETURN"), cancellable = true)
    private void drivebywire$getDirectSignal(BlockPos pos, Direction dir, CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof Level level && !level.isClientSide) {
            BlockPos targetPos = pos.relative(dir.getOpposite());
            Ship s = VSGameUtilsKt.getShipObjectManagingPos(level, targetPos);
            if (s instanceof LoadedServerShip ss) {
                int wireSignal = ShipWireNetworkManager.get(ss)
                        .map(m -> m.getSignalAt(targetPos, dir))
                        .orElse(0);
                if (wireSignal > cir.getReturnValue()) {
                    cir.setReturnValue(wireSignal);
                }
            }
        }
    }
}
