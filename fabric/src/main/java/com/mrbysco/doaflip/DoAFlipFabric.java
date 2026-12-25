package com.mrbysco.doaflip;

import com.mrbysco.doaflip.config.FlipConfig;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.ModConfigEvents;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ClientModInitializer;

public class DoAFlipFabric implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.CLIENT, FlipConfig.clientSpec);
		ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID);
		ModConfigEvents.loading(Constants.MOD_ID).register((config) -> {
			FlipConfig.refreshCache();
		});
		ModConfigEvents.reloading(Constants.MOD_ID).register((config) -> {
			FlipConfig.refreshCache();
		});
	}
}
