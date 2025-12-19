package com.example;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.network.chat.Component;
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
//			LOGGER.info("Raw info:");
//			LOGGER.info(msg.toString());
//			LOGGER.info("Collapsed info:");
//			// What does getString(num) do...?
//			// From testing, getString(num) returns the string, without formatting,
//			// up to that length of characters.
//			LOGGER.info(msg.getString(8));
			LOGGER.info("Siblings:");
			for(Component comp : msg.getSiblings()) {
				LOGGER.info(comp.toString());
			}

			// 256 used instead of infinity incase some random message comes in
			// that's several lines long and just generally not normal output from this scenario.
			String raw = msg.getString(256);
		});
		LOGGER.info("IncrePara - Initialized client successfully");
	}
}