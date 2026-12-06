package edn.stratodonut.drivebywire.client;

import edn.stratodonut.drivebywire.WirePackets;
import edn.stratodonut.drivebywire.WirePonders;
import net.fabricmc.api.ClientModInitializer;

public class DriveByWireClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PonderTags.register();
        WirePonders.register();
        ClientWireNetworkHandler.register();
        WirePackets.registerClientPackets();
    }
}
