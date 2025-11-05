package CoreSystem;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LogMaintenance {

    // BASIC LOG WRITER METHOD
    // Appends (adds) a log message into a given file.
    // Used for booking, cancellation, and event creation logs.
    public static void writeLog(String filename, String message) {
        try (FileWriter fw = new FileWriter(filename, true)) {
            // true = append mode (keeps old logs, adds new ones)
            fw.write(LocalDateTime.now() + " → " + message + "\n");
        } catch (IOException e) {
            System.out.println("Cannot write log: " + e.getMessage());
        }
    }

    // BOOKING LOG
    // → Stores all successful ticket bookings in Bookings.txt
    public static void logBooking(String eventTitle, String participantName) {
        writeLog("Bookings.txt", participantName + " booked for " + eventTitle);
    }

    // CANCELLATION LOG
    // → Stores all ticket cancellations in Cancellations.txt
    public static void logCancellation(String eventTitle, String participantName) {
        writeLog("Cancellations.txt", participantName + " cancelled for " + eventTitle);
    }

    // EVENT CREATION LOG
    // → Logs when admin creates a new event in Events.txt
    public static void logEvent(String eventTitle) {
        writeLog("Events.txt", "Event created: " + eventTitle);
    }
}
