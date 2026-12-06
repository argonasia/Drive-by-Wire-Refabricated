package edn.stratodonut.drivebywire;

import edn.stratodonut.drivebywire.compat.LinkedControllerWireServerHandler;
import edn.stratodonut.drivebywire.compat.TweakedControllerWireServerHandler;
import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import edn.stratodonut.drivebywire.wire.WorldChannelSet;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

import java.util.Comparator;
import java.util.EnumSet;

public class ServerEvents {
    public ServerEvents() {}

    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            LinkedControllerWireServerHandler.tick(world);
            TweakedControllerWireServerHandler.tick(world);
        });
    }

    public static void onNeighborNotify(ServerLevel level, BlockPos pos, EnumSet<Direction> notifiedSides) {
        Ship s = VSGameUtilsKt.getShipObjectManagingPos(level, pos);
        if (s instanceof LoadedServerShip ss) {
            BlockState state = level.getBlockState(pos);
            if (state.isSignalSource()) {
                int maxSignal = EnumSet.allOf(Direction.class).stream()
                        .map(d -> state.getSignal(level, pos, d))
                        .max(Comparator.naturalOrder())
                        .orElse(0);
                ShipWireNetworkManager.get(ss).ifPresent(m -> m.setSource(level, pos,
                        WorldChannelSet.WORLD_REDSTONE_CHANNEL, maxSignal)
                );
            }

            for (Direction d : notifiedSides) {
                BlockPos nPos = pos.relative(d);
                BlockState nState = level.getBlockState(nPos);
                if (!nState.isSignalSource()) {
                    ShipWireNetworkManager.get(ss).ifPresent(m -> m.setSource(level, nPos,
                            WorldChannelSet.WORLD_REDSTONE_CHANNEL, level.getBestNeighborSignal(nPos))
                    );
                }
            }
        }
    }
}
