package Model;

public class Ticket {
    private String ticketId;
    private Event event;
    private Participant participant;
    private double paidAmount;

    public Ticket(String ticketId, Participant participant, Event event, double paidAmount) {
        this.ticketId = ticketId;
        this.participant = participant;
        this.event = event;
        this.paidAmount = paidAmount;
    }

    public String getTicketId() { return ticketId; }
    public Event getEvent() { return event; }
    public Participant getParticipant() { return participant; }
    public double getPaidAmount() { return paidAmount; }

    public String generateTicketText() {
        return "Ticket ID: " + ticketId +
               "\nName: " + participant.getName() +
               "\nEvent: " + event.getTitle() +
               "\nDate: " + event.getDate() +
               "\nTime: " + event.getTime() +
               "\nVenue: " + event.getVenue() +
               "\nPaid: ₹" + paidAmount;
    }

    @Override
    public String toString() {
        return generateTicketText();
    }
}
