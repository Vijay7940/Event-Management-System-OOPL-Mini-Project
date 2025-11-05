package User;

import Model.Ticket;
import Model.Event;
import Model.Participant;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

/*
 * PDF ticket for the user.
 */
public class DigitalTicket {

    public static void generatePDF(Ticket ticket) {
        if (ticket == null) {
            System.out.println("Cannot generate PDF. Ticket is null.");
            return;
        }

        String filename = ticket.getTicketId() + "_Ticket.pdf";

        try {
            Document doc = new Document(PageSize.A5);
            PdfWriter.getInstance(doc, new FileOutputStream(filename));
            doc.open();

            // ========== HEADER ==========
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 22, Font.BOLD);
            Paragraph header = new Paragraph("EVENT ADMISSION TICKET", titleFont);
            header.setAlignment(Element.ALIGN_CENTER);
            header.setSpacingAfter(20f);
            doc.add(header);

            // Fetch event and participant data
            Event event = ticket.getEvent();
            Participant user = ticket.getParticipant();

            // ========== MAIN CONTENT ==========
            Font label = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Font value = new Font(Font.FontFamily.HELVETICA, 12);

            doc.add(makeLine("Ticket ID:", ticket.getTicketId(), label, value));
            doc.add(makeLine("Participant:", user.getName(), label, value));
            doc.add(makeLine("Event Title:", event.getTitle(), label, value));
            doc.add(makeLine("Event Type:", event.getType(), label, value));
            doc.add(makeLine("Date:", event.getDate(), label, value));
            doc.add(makeLine("Time:", event.getTime(), label, value));
            doc.add(makeLine("Venue:", event.getVenue(), label, value));
            doc.add(makeLine("Ticket Price:", "₹" + event.getTicketPrice(), label, value));
            doc.add(makeLine("Seats Booked:", event.getSeatsBooked() + "/" + event.getMaxSeats(), label, value));

            // Extra spacing
            doc.add(new Paragraph("\n"));

            // ========== DESCRIPTION (Optional Section) ==========
            Paragraph descTitle = new Paragraph("Event Description:", label);
            descTitle.setSpacingAfter(5);
            doc.add(descTitle);

            Paragraph desc = new Paragraph(event.getDescription() == null ? "" : event.getDescription(), value);
            desc.setIndentationLeft(15);
            desc.setSpacingAfter(20);
            doc.add(desc);

            // ========== FOOTER ==========
            Paragraph footer = new Paragraph("Show this ticket at entry.\nThank you for booking!",
                    new Font(Font.FontFamily.HELVETICA, 11, Font.ITALIC));
            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(20);
            doc.add(footer);

            doc.close();
            System.out.println("PDF Ticket saved as " + filename);

        } catch (Exception e) {
            System.out.println("Error creating PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /*
     * Helper method to print ticket fields in aligned format.
     */
    private static Paragraph makeLine(String label, String val, Font labelFont, Font valFont) {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + " ", labelFont));
        p.add(new Chunk(val == null ? "" : val, valFont));
        p.setSpacingAfter(8);
        return p;
    }
}
