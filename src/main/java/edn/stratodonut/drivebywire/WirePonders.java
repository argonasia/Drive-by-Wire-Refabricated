package edn.stratodonut.drivebywire;

import com.simibubi.create.foundation.ponder.PonderRegistrationHelper;
import com.simibubi.create.foundation.ponder.PonderRegistry;
import edn.stratodonut.drivebywire.client.PonderScenes;
import edn.stratodonut.drivebywire.client.PonderTags;

public class WirePonders {
    static final PonderRegistrationHelper HELPER = new PonderRegistrationHelper(DriveByWireMod.MOD_ID);

    public static void register() {
        HELPER.forComponents(WireItems.WIRE)
                .addStoryBoard("wires", PonderScenes::basicTut, PonderTags.SIGNAL_SOURCES)
                .addStoryBoard("lectern", PonderScenes::lecternTut, PonderTags.SIGNAL_SOURCES);

        HELPER.forComponents(WireBlocks.BACKUP_BLOCK)
                .addStoryBoard("save", PonderScenes::saveTut)
                .addStoryBoard("link", PonderScenes::linkTut);

        PonderRegistry.TAGS.forTag(PonderTags.SIGNAL_SOURCES)
                .add(WireItems.WIRE)
                .add(WireBlocks.BACKUP_BLOCK);
    }
}
