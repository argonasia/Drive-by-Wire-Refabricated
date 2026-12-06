package edn.stratodonut.drivebywire.mixin.client;

import edn.stratodonut.drivebywire.client.ClientWireNetworkHandler;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MixinMouseHandler {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void drivebywire$onScroll(long windowPointer, double xOffset, double yOffset, CallbackInfo ci) {
        if (ClientWireNetworkHandler.onMouseScroll(yOffset)) {
            ci.cancel();
        }
    }
}
