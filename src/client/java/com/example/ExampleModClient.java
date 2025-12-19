package com.example;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleModClient implements ClientModInitializer {

	public static final String MOD_ID = "IncrePara-Scanner";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ClientReceiveMessageEvents.GAME.register((msg, overlay) -> {
			// Copied directly from docs:
			/*
			Overlay is whether the message will be displayed in the action bar.
				Use ClientReceiveMessageEvents.ALLOW_GAME to toggle overlay.
			 */
			LOGGER.info("IncrePara Scanner message detected:");
			LOGGER.info(msg.toString());
		});
		LOGGER.info("IncrePara - Initialized client successfully");
	}
}