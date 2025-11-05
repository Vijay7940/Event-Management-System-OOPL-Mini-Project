package Admin;

import java.util.Map;
import Model.Event;
import CoreSystem.LogMaintenance;
import CoreSystem.NotificationThread;

public class DeleteEvent {

     /*
     * Deletes an event from the event list based on the provided event ID.
     */
    public static void delete(Map<String, Event> events, String id) {

        // Validate event ID
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Invalid Event ID.");
            return;
        }

        // Ensure the map is not null
        if (events == null) {
            System.out.println("Event list is not available.");
            return;
        }

        // Remove event from map
        // remove() returns the removed Event object OR null if key not found
        Event removed = events.remove(id.trim());

        // If no event exists with the given ID
        if (removed == null) {
            System.out.println("No event found with ID " + id);
            return;
        }

        // Write deletion info to log file
        LogMaintenance.writeLog("Cancellations.txt",
                "Event deleted: " + removed.getTitle());

        // Send asynchronous notification to users
        NotificationThread.sendAsync("Event cancelled: " + removed.getTitle());

        // Inform admin about successful deletion
        System.out.println("Event " + id + " removed successfully.");
    }
}
