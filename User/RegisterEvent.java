package User;

import java.util.Map;
import java.util.Scanner;

import Model.Event;
import Model.Participant;
import Model.Ticket;
import Model.Payment;

import CoreSystem.LogMaintenance;
import CoreSystem.NotificationThread;
import CoreSystem.EmailService;

public class RegisterEvent {

    public static void register(Map<String, Event> events, Map<String, Ticket> tickets, Scanner sc) {

        System.out.println("\n=== Register for Event ===");

        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        ViewEvents.show(events);

        System.out.print("Enter Event ID to register: ");
        String eventId = sc.nextLine();

        Event event = events.get(eventId);

        if (event == null) {
            System.out.println("Invalid Event ID.");
            return;
        }

        //  Input participant details
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        // Ticket Type Input
        System.out.print("Ticket Type (Student/Professional): ");
        String tType = sc.nextLine();
        String idnum;

        // If Student must enter PRN
        if (tType.equalsIgnoreCase("student")) {
            System.out.print("ID Number (PRN): ");
            idnum = sc.nextLine();
        }
        else {
            // If Professional → set PRN to "N/A"
            idnum = "N/A";
        }

        Participant p = new Participant(name, email, idnum, tType);

        //  Calculate amount (student = 20% discount)
        double amount = event.getTicketPrice();
        if (tType.equalsIgnoreCase("student")) {
            amount *= 0.8;
        }

        //  Payment
        System.out.print("Payment mode (UPI/Cash/Card): ");
        String mode = sc.nextLine();

        boolean paid = Payment.processPayment(amount, mode);
        if (!paid) {
            System.out.println("Payment failed. Registration aborted.");
            return;
        }

        //  Book seat
        boolean booked = event.bookSeat();
        if (!booked) {
            System.out.println("Seats full. Cannot register.");
            return;
        }

        //  Generate Ticket ID
        String ticketId = "T" + (tickets.size() + 1);

        Ticket ticket = new Ticket(ticketId, p, event, amount);
        tickets.put(ticketId, ticket);

        //  System logs and notifications
        LogMaintenance.logBooking(event.getTitle(), p.getName());
        NotificationThread.sendAsync("Booking confirmed for " + p.getName() + " (" + ticketId + ")");

        //  Generate PDF ticket
        DigitalTicket.generatePDF(ticket);
        String pdfPath = ticket.getTicketId() + "_Ticket.pdf";

        // Email ticket with PDF attachment
        EmailService.sendEmailWithAttachment(
                email,
                "Your Event Ticket - " + event.getTitle(),
                "Hi " + name + ",\n\nYour registration is confirmed.\n" +
                        "Ticket ID: " + ticketId + "\nEvent: " + event.getTitle() +
                        "\n\nYour PDF ticket is attached.\n\nThank you!",
                pdfPath
        );

        System.out.println("\nRegistration successful. Ticket ID: " + ticketId);
        System.out.println(ticket.generateTicketText());
    }
}
