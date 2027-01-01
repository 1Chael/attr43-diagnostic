package dev.attr43diag;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Attr43Diag implements ModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("attr43diag");

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            for (var a : BuiltInRegistries.ATTRIBUTE) {
                LOGGER.info("ATTR {} {}", BuiltInRegistries.ATTRIBUTE.getId(a), BuiltInRegistries.ATTRIBUTE.getKey(a));
            }
        });
    }
}
