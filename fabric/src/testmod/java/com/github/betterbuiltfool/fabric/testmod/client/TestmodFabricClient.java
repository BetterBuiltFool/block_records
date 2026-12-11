package com.github.betterbuiltfool.fabric.testmod.client;

import com.github.betterbuiltfool.testmod.client.TestmodClient;
import net.fabricmc.api.ClientModInitializer;

public class TestmodFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
        TestmodClient.init();
    }
}
