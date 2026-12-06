package edn.stratodonut.drivebywire.mixin.compat;

import com.llyycci.create_tweaked_controllers.block.TweakedLecternControllerBlockEntity;
import edn.stratodonut.drivebywire.compat.TweakedControllerWireServerHandler;
import edn.stratodonut.drivebywire.util.HubItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.llyycci.create_tweaked_controllers.packet.TweakedLinkedControllerStopLecternPacket", remap = false)
public class MixinTweakedControllerStopLecternPacket {
    @Inject(method = "handleLectern", at = @At("RETURN"), remap = false)
    private void mixinHandleLectern(ServerPlayer player, TweakedLecternControllerBlockEntity lectern, CallbackInfo ci) {
        TweakedControllerWireServerHandler.reset(player.level(), lectern.getBlockPos());
    }

    @Inject(method = "handleItem", at = @At("RETURN"), remap = false)
    private void mixinHandleItem(ServerPlayer player, ItemStack heldItem, CallbackInfo ci) {
        HubItem.ifHubPresent(heldItem, pos -> TweakedControllerWireServerHandler.reset(player.level(), pos));
    }
}
