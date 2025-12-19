package com.example;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

import java.util.LinkedList;
import java.util.Queue;
import java.util.function.Function;

public class Utils {

    /**
     * Scans through all the hover-events of a component, passing all of them into the action.
     * The action can be thought of as a consumer. However, if the consumer returns True ever
     * then the looping will stop and this function will return immediately
     * @param component The component to scan for HoverEvents.
     * @param action The action to take on each HoverEvent.
     */
    public static void scanHoverEvents(Component component, Function<HoverEvent, Boolean> action) {
        // Note: While the recursive method theoretically could work
        // I wanted to avoid the chance of a component-inside-itself situation
        // and also an extremely deep component list
        // so this only goes up to about 100.
        int forceStopCounter = 100;
        Queue<Component> toProcess = new LinkedList<>();
        toProcess.add(component);

        while(!toProcess.isEmpty()) {
            if(forceStopCounter <= 0) {
                ExampleModClient.LOGGER.warn("Extremely deep component tree (over 100 deep?) caughtblocked in scanHoverEvents. Skipping {} components.", toProcess);
                return;
            }
            forceStopCounter--;

            var toCheck = toProcess.poll();
            var style = toCheck.getStyle();
            var hoverEvent = style.getHoverEvent();
            if(hoverEvent == null) {
                continue;
            }
            // process hover event
            Boolean actionResult = action.apply(hoverEvent);
            if(Boolean.TRUE.equals(actionResult)) {
                // Force-end loop here.
                return;
            }
        }
    }
}
