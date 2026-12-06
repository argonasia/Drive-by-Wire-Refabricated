package edn.stratodonut.drivebywire.network;

import com.simibubi.create.foundation.networking.SimplePacketBase;
import edn.stratodonut.drivebywire.WireSounds;
import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

public class WireAddConnectionPacket extends SimplePacketBase {
    long shipId;
    long start;
    long end;
    int dir;
    String channel;

    public WireAddConnectionPacket() {}
    public WireAddConnectionPacket(long shipId, BlockPos start, BlockPos end, Direction dir, String channel) {
        this.shipId = shipId;
        this.start = start.asLong();
        this.end = end.asLong();
        this.dir = dir.get3DDataValue();
        this.channel = channel;
    }
    public WireAddConnectionPacket(FriendlyByteBuf buf) {
        this.shipId = buf.readLong();
        this.start = buf.readLong();
        this.end = buf.readLong();
        this.dir = buf.readInt();
        this.channel = buf.readUtf();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeLong(shipId);
        buffer.writeLong(start);
        buffer.writeLong(end);
        buffer.writeInt(dir);
        buffer.writeUtf(channel);
    }

    @Override
    public boolean handle(Context context) {
        context.enqueueWork(() -> {
            ServerPlayer sender = context.getSender();
            if (sender == null) return;
            Ship s = VSGameUtilsKt.getShipObjectWorld(sender.level()).getLoadedShips().getById(shipId);
            if (s instanceof LoadedServerShip ss) {
                ShipWireNetworkManager m = ShipWireNetworkManager.getOrCreate(ss);
                ShipWireNetworkManager.CONNECTION_RESULT result = m.createConnection(sender.level(), BlockPos.of(start), BlockPos.of(end), Direction.from3DDataValue(dir), channel);
                if (result.isSuccess()) {
                    sender.level().playSound(null, BlockPos.of(end), WireSounds.PLUG_IN,
                            SoundSource.BLOCKS, 1, 1);
                } else {
                    sender.displayClientMessage(Component.literal(result.getDescription()).withStyle(Style.EMPTY.withColor(ChatFormatting.RED)), true);
                }
            }
        });
        return true;
    }
}
