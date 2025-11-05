package Admin;

import java.util.Map;
import Model.Event;

public class ViewAllEvents {

     /*
     * Displays all events stored in the system.
     */
    public static void displayAll(Map<String, Event> events) {

        System.out.println("\n==== All Events ====");

        // Check if events map is null or empty
        if (events == null || events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        // Loop through all events and display details
        for (Event e : events.values()) {
            if (e == null) {
                System.out.println("Invalid event entry found.");
                continue;
            }

            System.out.println(e);
        }
    }
}
