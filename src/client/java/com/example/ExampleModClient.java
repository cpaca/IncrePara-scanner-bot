package com.example;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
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
//			LOGGER.info("IncrePara Scanner message detected:");
//			LOGGER.info("Raw info:");
//			LOGGER.info(msg.toString());
//			LOGGER.info("Collapsed info:");
//			// What does getString(num) do...?
//			// From testing, getString(num) returns the string, without formatting,
//			// up to that length of characters.
//			LOGGER.info(msg.getString(8));
//			LOGGER.info("Siblings:");
//			for(Component comp : msg.getSiblings()) {
//				LOGGER.info(comp.toString());
//			}

			// 256 used instead of infinity incase some random message comes in
			// that's several lines long and just generally not normal output from this scenario.
			String raw = msg.getString(256);

			// Is this message of "harvest-spirit" type
			boolean isHarvSpirMsg;
            isHarvSpirMsg = raw.equals("\uD83C\uDF3D A Harvest Spirit is appearing in 60 seconds.");
			if(isHarvSpirMsg) {
				processHarvSpiritMsg(msg);
			}
		});
		LOGGER.info("IncrePara - Initialized client successfully");
	}

	private void processHarvSpiritMsg(Component msg) {
		Utils.scanHoverEvents(msg, hoverEvent -> {
			if(!(hoverEvent instanceof HoverEvent.ShowText(Component text))) {
				// tf is this?
				return false;
			}
			LOGGER.info("Harvest spirit early-process message:");
			LOGGER.info(text.getString());
			LOGGER.info("End of harvest spirit early-process message.");
			// Strictly, that last message isn't needed - but I imagine it makes it easier for python side.

			return true;

			// I put all the processing below to try to figure out what kind of crops and what worlds those correspond to
			// Then I realized, hold on, all that processing will be done by python side. Can't I just spit it all into logs?

//			String[] expected = {"The ", "Harvest Spirit", " wants:", "\n", "\n"};
//			int worldNum = -1;
//			boolean expectDash = false;
//			for(int i = 0; i < text.getSiblings().size(); i++) {
//				var sibling = text.getSiblings().get(i);
//				if(i <= 5) {
//					String expect = expected[i];
//					if(!expect.equals(sibling.getString())) {
//						LOGGER.warn("Cancelled a harvest spirit early-process message: Expected to read [{}], got [{}]", expect, sibling.getString());
//						return false;
//					}
//				}
//
//				if(worldNum > 0) {
//					// Either processing the dash after the worldNum or processing the actual crop
//					if(expectDash) {
//						expectDash = false;
//					}
//					else {
//
//					}
//				}
//			}
        });
	}
}