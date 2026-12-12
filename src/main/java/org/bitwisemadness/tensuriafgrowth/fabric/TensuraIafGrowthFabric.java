//? if fabric {
/*package org.bitwisemadness.tensuriafgrowth.fabric;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;

/^*
 * The fabric entrypoint. Phase 1 ships the loader presence: the
 * dragon-growth mixin set targets the I&F CE 2.2 neoforge API and the CE
 * fabric line lags (2.0-beta), so the integration conditions out under
 * the //? if !fabric gate until the fabric line catches up. The datagen
 * and the config land with the integration phases.
 ^/
public final class TensuraIafGrowthFabric implements ModInitializer {

    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOGGER.info("Tensura IaF Growth (fabric) initialized - Phase 1: the loader presence");
    }
}

*///?}
