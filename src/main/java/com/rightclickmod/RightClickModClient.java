package com.rightclickmod;

import com.rightclickmod.config.RightClickConfig;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RightClickModClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("rightclickmod");

    @Override
    public void onInitializeClient() {
        RightClickConfig.load();
        LOGGER.info("[RightClickMod] Client initialized");
    }
}
