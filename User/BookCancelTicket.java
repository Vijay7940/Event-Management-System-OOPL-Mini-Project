package User;

import java.util.Map;
import java.util.Scanner;

import Model.Event;
import Model.Ticket;

import CoreSystem.LogMaintenance;
import CoreSystem.NotificationThread;
import CoreSystem.EmailService;

public class BookCancelTicket {

    public static void manage(Map<String, Event> events, Map<String, Ticket> tickets, Scanner sc) {

        System.out.println("\n1. Cancel Ticket");
        System.out.println("2. View My Tickets");
        System.out.print("Choose: ");
        String ch = sc.nextLine();

        // CANCEL TICKET
        if (ch.equals("1")) {

            System.out.print("Enter Ticket ID to cancel: ");
            String tid = sc.nextLine();

            Ticket t = tickets.remove(tid);   // Remove ticket from system

            if (t == null) {
                System.out.println("Ticket not found.");
                return;
            }

            Event e = t.getEvent();

            // restore event seat
            e.cancelSeat();

            // log + notify
            LogMaintenance.logCancellation(e.getTitle(), t.getParticipant().getName());
            NotificationThread.sendAsync("Ticket cancelled: " + tid);

            // print confirmation
            System.out.println("Ticket " + tid + " cancelled.");

            // send cancellation email
            EmailService.sendEmail(
                    t.getParticipant().getEmail(),
                    "Ticket Cancellation - " + e.getTitle(),
                    "Hi " + t.getParticipant().getName() +
                            ",\n\nYour ticket (ID: " + tid + ") has been cancelled successfully.\n" +
                            "Event: " + e.getTitle() +
                            "\n\nWe hope to see you again."
            );

            // delete PDF Ticket from system
            String pdfFile = tid + "_Ticket.pdf";
            java.io.File file = new java.io.File(pdfFile);

            if (file.exists()) {
                if (file.delete()) {
                    System.out.println("PDF file deleted: " + pdfFile);
                } else {
                    System.out.println("Failed to delete PDF file: " + pdfFile);
                }
            } else {
                System.out.println("PDF file not found. (Maybe not generated earlier)");
            }
        }

        // VIEW ALL MY TICKETS
        else if (ch.equals("2")) {

            if (tickets.isEmpty()) {
                System.out.println("No tickets found.");
                return;
            }

            for (Ticket t : tickets.values()) {
                System.out.println("----");
                System.out.println(t.generateTicketText());
            }
        }

        // INVALID OPTION
        else {
            System.out.println("Invalid choice.");
        }
    }
}
