package com.blocksremaining;

import net.fabricmc.api.ClientModInitializer;
import org.polyfrost.oneconfig.api.hud.v1.HudManager;

public final class BlocksRemaining implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudManager.register(new BlocksHud(), "blocksremaining");
    }
}
