package edn.stratodonut.drivebywire;

import com.simibubi.create.foundation.networking.SimplePacketBase;
import edn.stratodonut.drivebywire.network.*;
import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Function;

public enum WirePackets {
    FULL_SYNC(WireNetworkFullSyncPacket.class, WireNetworkFullSyncPacket::new, NetworkDirection.PLAY_TO_CLIENT),

    CREATE_CONNECTION(WireAddConnectionPacket.class, WireAddConnectionPacket::new, NetworkDirection.PLAY_TO_SERVER),
    REMOVE_CONNECTION(WireRemoveConnectionPacket.class, WireRemoveConnectionPacket::new, NetworkDirection.PLAY_TO_SERVER),
    REQUEST_SYNC(WireNetworkRequestSyncPacket.class, WireNetworkRequestSyncPacket::new, NetworkDirection.PLAY_TO_SERVER),
    LINK_NETWORKS(WireLinkNetworksPacket.class, WireLinkNetworksPacket::new, NetworkDirection.PLAY_TO_SERVER);

    public static final ResourceLocation CHANNEL_NAME = new ResourceLocation(DriveByWireMod.MOD_ID, "main");
    public static final int NETWORK_VERSION = 3;
    public static final String NETWORK_VERSION_STR = String.valueOf(NETWORK_VERSION);

    private final Class<? extends SimplePacketBase> type;
    private final Function<FriendlyByteBuf, ? extends SimplePacketBase> factory;
    private final NetworkDirection direction;

    <T extends SimplePacketBase> WirePackets(Class<T> type, Function<FriendlyByteBuf, T> factory,
                                             NetworkDirection direction) {
        this.type = type;
        this.factory = factory;
        this.direction = direction;
    }

    public static void registerPackets() {
        for (WirePackets packet : values()) {
            if (packet.direction == NetworkDirection.PLAY_TO_SERVER) {
                ResourceLocation id = new ResourceLocation(DriveByWireMod.MOD_ID, packet.name().toLowerCase());
                ServerPlayNetworking.registerGlobalReceiver(id, (server, player, handler, buf, responseSender) -> {
                    SimplePacketBase pkt = packet.factory.apply(buf);
                    server.execute(() -> pkt.handle(new SimplePacketBase.Context(server, handler, player)));
                });
            }
        }
    }

    @Environment(EnvType.CLIENT)
    public static void registerClientPackets() {
        for (WirePackets packet : values()) {
            if (packet.direction == NetworkDirection.PLAY_TO_CLIENT) {
                ResourceLocation id = new ResourceLocation(DriveByWireMod.MOD_ID, packet.name().toLowerCase());
                ClientPlayNetworking.registerGlobalReceiver(id, (client, handler, buf, responseSender) -> {
                    SimplePacketBase pkt = packet.factory.apply(buf);
                    client.execute(() -> pkt.handle(new SimplePacketBase.Context(client, handler, null)));
                });
            }
        }
    }

    @Environment(EnvType.CLIENT)
    public static void sendToServer(SimplePacketBase packet) {
        ResourceLocation id = getPacketId(packet);
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        packet.write(buf);
        ClientPlayNetworking.send(id, buf);
    }

    public static void sendToNear(ServerLevel world, BlockPos pos, int range, SimplePacketBase packet) {
        ResourceLocation id = getPacketId(packet);
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        packet.write(buf);
        for (ServerPlayer player : PlayerLookup.around(world, pos, range)) {
            ServerPlayNetworking.send(player, id, new FriendlyByteBuf(buf.copy()));
        }
    }

    public static void sendToPlayer(ServerPlayer player, SimplePacketBase packet) {
        ResourceLocation id = getPacketId(packet);
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        packet.write(buf);
        ServerPlayNetworking.send(player, id, buf);
    }

    private static ResourceLocation getPacketId(SimplePacketBase packet) {
        for (WirePackets wp : values()) {
            if (wp.type == packet.getClass()) {
                return new ResourceLocation(DriveByWireMod.MOD_ID, wp.name().toLowerCase());
            }
        }
        throw new IllegalArgumentException("Unregistered packet: " + packet.getClass());
    }

    private enum NetworkDirection {
        PLAY_TO_CLIENT, PLAY_TO_SERVER
    }
}
