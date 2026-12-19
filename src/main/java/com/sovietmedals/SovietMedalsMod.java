package com.sovietmedals;

import com.sovietmedals.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SovietMedalsMod implements ModInitializer {
    public static final String MOD_ID = "sovietmedals";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        LOGGER.info("Soviet Medals 3D 1K Mod initialized!");
    }
}
