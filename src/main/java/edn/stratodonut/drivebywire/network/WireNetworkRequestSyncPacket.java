package edn.stratodonut.drivebywire.network;

import com.simibubi.create.foundation.networking.SimplePacketBase;
import edn.stratodonut.drivebywire.WirePackets;
import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

public class WireNetworkRequestSyncPacket extends SimplePacketBase {
    long shipId;

    public WireNetworkRequestSyncPacket() {}
    public WireNetworkRequestSyncPacket(long id) {
        shipId = id;
    }
    public WireNetworkRequestSyncPacket(FriendlyByteBuf buf) {
        shipId = buf.readLong();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeLong(shipId);
    }

    @Override
    public boolean handle(Context context) {
        context.enqueueWork(() -> {
            ServerPlayer sender = context.getSender();
            if (sender == null) return;
            Ship s = VSGameUtilsKt.getShipObjectWorld(sender.level()).getLoadedShips().getById(shipId);
            if (s instanceof LoadedServerShip ss) {
                ShipWireNetworkManager.get(ss).ifPresent(
                        m -> WirePackets.sendToPlayer(sender,
                                new WireNetworkFullSyncPacket(shipId, m.serialiseToNbt(sender.level(), BlockPos.ZERO, true)))
                );
            }
        });
        return true;
    }
}
