package Admin;

import java.util.Map;
import java.util.Scanner;
import Model.Event;
import CoreSystem.LogMaintenance;
import CoreSystem.NotificationThread;

public class CreateEvent {

    public static Event create(Scanner sc, Map<String, Event> events) {

        System.out.println("\n=== Create New Event ===");

        // Event ID
        System.out.print("Enter Event ID (e.g., E101): ");
        String eventId = sc.nextLine().trim();
        if (events.containsKey(eventId)) {
            System.out.println("\nEVENT REJECTED!");
            System.out.println("Event ID already exists. Please use a unique ID.");
            return null;
        }

        // Title
        System.out.print("Enter Event Title: ");
        String title = sc.nextLine().trim();

        // Type
        System.out.print("Enter Event Type (Seminar, Workshop, Cultural, etc.): ");
        String type = sc.nextLine().trim();

        // Date
        System.out.print("Enter Date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();

        // Starting Time
        System.out.print("Enter Time (e.g., 02.00 PM): ");
        String time = sc.nextLine().trim();

        // Venue
        System.out.print("Enter Venue: ");
        String venue = sc.nextLine().trim();

        // Max Seats
        System.out.print("Enter Maximum Seats: ");
        int maxSeats = Integer.parseInt(sc.nextLine().trim());

        // Price
        System.out.print("Enter Ticket Price: ");
        double price = Double.parseDouble(sc.nextLine().trim());

        // Description
        System.out.print("Enter Description: ");
        String desc = sc.nextLine().trim();

        for (Event ev : events.values()) {

            boolean sameDate = ev.getDate().equalsIgnoreCase(date);
            boolean sameTime = ev.getTime().equalsIgnoreCase(time);
            boolean sameVenue = ev.getVenue().equalsIgnoreCase(venue);

            if (sameDate && sameTime && sameVenue) {
                System.out.println("\nEVENT REJECTED!");
                System.out.println("Another event already exists on:");
                System.out.println("Date : " + date);
                System.out.println("Time : " + time);
                System.out.println("Venue: " + venue);
                return null;
            }

            // -----------------------------------------------------
            // 2️⃣ Duplicate Date + Title — BLOCK (Realistic Rule)
            // -----------------------------------------------------
            if (sameDate && ev.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nEVENT REJECTED!");
                System.out.println("Event with same title already exists on this date.");
                return null;
            }

            // -----------------------------------------------------
            // 3️⃣ (Realistic) Prevent overlapping events at SAME VENUE
            // (Assuming each event takes 1 hour)
            // -----------------------------------------------------
            if (sameVenue && sameDate) {
                if (isOverlapping(ev.getTime(), time)) {
                    System.out.println("\nEVENT REJECTED – TIME OVERLAP!");
                    System.out.println("That venue is already booked during this time.");
                    return null;
                }
            }
        }


        // If validations pass → Create Event
        Event event = new Event(eventId, title, type, date, time, venue, maxSeats, price, desc);

        LogMaintenance.logEvent(title);
        NotificationThread.sendAsync("New Event Created: " + title);

        System.out.println("\nEvent created successfully!");

        return event;
    }




       // TIME OVERLAP CHECKER

    private static boolean isOverlapping(String time1, String time2) {
        int t1 = convertToMinutes(time1);
        int t2 = convertToMinutes(time2);

        // EVENTS ARE 1-HOUR BY DEFAULT
        int end1 = t1 + 60;
        int end2 = t2 + 60;

        return (t1 < end2 && t2 < end1);
    }

    private static int convertToMinutes(String time) {
        try {
            String[] parts = time.split(" ");
            String[] hm = parts[0].split("\\.");

            int hour = Integer.parseInt(hm[0]);
            int min = Integer.parseInt(hm[1]);
            boolean isPM = parts[1].equalsIgnoreCase("PM");

            if (hour == 12) hour = 0;
            if (isPM) hour += 12;

            return hour * 60 + min;
        } catch (Exception e) {
            return -1; // fallback
        }
    }
}
