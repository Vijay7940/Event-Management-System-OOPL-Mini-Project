package User;

import java.util.Map;
import Model.Event;

public class ViewEvents {

    public static void show(Map<String, Event> events) {

        System.out.println("\n=== Available Events ===");

        // Check if event list is empty
        if (events == null || events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        int count = 1;

        // Loop through all events
        for (Event e : events.values()) {
            System.out.println("\n----------------------------");
            System.out.println("Event No: " + count++);
            System.out.println("Event ID: " + e.getEventId());
            System.out.println("Title   : " + e.getTitle());
            System.out.println("Type    : " + e.getType());
            System.out.println("Date    : " + e.getDate());
            System.out.println("Time    : " + e.getTime());
            System.out.println("Venue   : " + e.getVenue());
            System.out.println("Seats   : " + e.seatsLeft() + "/" + e.getMaxSeats());
            System.out.println("Price   : ₹" + e.getTicketPrice());
            System.out.println("Details : " + e.getDescription());
        }

        System.out.println("\n----------------------------");
    }
}
