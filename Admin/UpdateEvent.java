package Admin;

import java.util.Map;
import java.util.Scanner;
import Model.Event;
import CoreSystem.LogMaintenance;
import CoreSystem.NotificationThread;

public class UpdateEvent {

    /*
     * Updates selected event details
     */
    public static void update(Map<String, Event> events, Scanner sc) {

        System.out.print("Enter Event ID to update: ");
        String id = sc.nextLine().trim();

        // Check if event exists
        Event event = events.get(id);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }

        System.out.println("Updating event: " + event.getTitle());

        // Update Date
        System.out.print("New Date (leave blank to keep): ");
        String date = sc.nextLine().trim();
        if (!date.isEmpty()) {
            event.setDate(date);
        }

        // Update Time
        System.out.print("New Time (leave blank to keep): ");
        String time = sc.nextLine().trim();
        if (!time.isEmpty()) {
            event.setTime(time);
        }

        // Update Venue
        System.out.print("New Venue (leave blank to keep): ");
        String venue = sc.nextLine().trim();
        if (!venue.isEmpty()) {
            event.setVenue(venue);
        }

        // Update Max Seats
        System.out.print("New Max Seats (enter 0 to keep): ");
        String seatsS = sc.nextLine().trim();
        if (!seatsS.isEmpty()) {
            try {
                int newSeats = Integer.parseInt(seatsS);
                if (newSeats > 0) {
                    event.setMaxSeats(newSeats); // you need setter for maxSeats
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid seats input. Keeping old value.");
            }
        }

        // Update Ticket Price
        System.out.print("New Ticket Price (enter 0 to keep): ");
        String priceS = sc.nextLine().trim();
        if (!priceS.isEmpty()) {
            try {
                double newPrice = Double.parseDouble(priceS);
                if (newPrice > 0) {
                    event.setTicketPrice(newPrice);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid price input. Keeping old value.");
            }
        }

        // Log & Notify
        LogMaintenance.writeLog("Events.txt", "Updated event: " + id);
        NotificationThread.sendAsync("Event updated: " + event.getTitle());

        System.out.println("Event updated successfully.");
    }
}
