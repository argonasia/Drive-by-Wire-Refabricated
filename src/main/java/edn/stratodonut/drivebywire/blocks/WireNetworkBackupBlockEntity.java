package edn.stratodonut.drivebywire.blocks;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import edn.stratodonut.drivebywire.WireBlocks;
import edn.stratodonut.drivebywire.client.ClientWireNetworkHandler;
import edn.stratodonut.drivebywire.wire.ShipWireNetworkManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

import java.util.List;

public class WireNetworkBackupBlockEntity extends SmartBlockEntity {
    private CompoundTag backup = new CompoundTag();
    private boolean pendingLoad = false;

    public WireNetworkBackupBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }

    @Override
    protected void read(CompoundTag tag, boolean clientPacket) {
        super.read(tag, clientPacket);
        if (tag.contains("WireNetwork", Tag.TAG_COMPOUND)) {
            backup = tag.getCompound("WireNetwork");
            pendingLoad = true;
        }
    }

    @Override
    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        if (level != null) {
            Ship s = VSGameUtilsKt.getShipObjectManagingPos(level, worldPosition);
            if (s instanceof LoadedServerShip ss) {
                ShipWireNetworkManager.get(ss).ifPresent(m -> backup = m.serialiseToNbt(level, worldPosition));
            } else if (level.isClientSide && s != null) {
                ShipWireNetworkManager m = ClientWireNetworkHandler.getClientManagers(s.getId());
                if (m != null) {
                    backup = m.serialiseToNbt(level, worldPosition);
                }
            }
        }
        tag.put("WireNetwork", backup);
    }

    @Override
    public void initialize() {
        super.initialize();
        tryLoadPendingData();
    }

    public void tryLoadPendingData() {
        if (!pendingLoad || level == null || level.isClientSide || backup.isEmpty()) return;
        Ship s = VSGameUtilsKt.getShipObjectManagingPos(level, worldPosition);
        if (s instanceof LoadedServerShip ss) {
            ShipWireNetworkManager.loadIfNotExists(ss, level, backup, worldPosition, Rotation.NONE);
            pendingLoad = false;
        } else if (level instanceof ServerLevel serverLevel) {
            ((WireNetworkBackupBlock) WireBlocks.BACKUP_BLOCK.get()).scheduleLoadAttempt(serverLevel, worldPosition);
        }
    }
}
