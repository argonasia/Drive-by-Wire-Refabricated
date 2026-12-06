package edn.stratodonut.drivebywire.items;

import edn.stratodonut.drivebywire.WirePackets;
import edn.stratodonut.drivebywire.WireSounds;
import edn.stratodonut.drivebywire.network.WireNetworkFullSyncPacket;
import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

public class WireCutterItem extends Item {
    public WireCutterItem(Properties p_41383_) {
        super(p_41383_);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Ship s = VSGameUtilsKt.getShipManagingPos(level, pos);
        if (s == null) return InteractionResult.PASS;

        if (!level.isClientSide && s instanceof LoadedServerShip ss) {
            ShipWireNetworkManager.get(ss).ifPresent(m -> {
                if (m.getNetwork().containsKey(pos.asLong())) {
                    ShipWireNetworkManager.removeAllFromSource(level, pos);
                    level.playSound(null, pos, WireSounds.PLUG_OUT, SoundSource.BLOCKS, 1, 1);
                    if (context.getPlayer() instanceof ServerPlayer sp) {
                        sp.displayClientMessage(Component.literal("Removed all connections from source!"), true);
                        WirePackets.sendToPlayer(sp, new WireNetworkFullSyncPacket(ss.getId(), m.serialiseToNbt(level, BlockPos.ZERO)));
                    }
                }
            });
        }

        return InteractionResult.SUCCESS;
    }
}
