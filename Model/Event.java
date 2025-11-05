package Model;

public class Event {

    // EVENT BASIC DETAILS
    private String eventId;
    private String title;
    private String type;
    private String date;
    private String time;
    private String venue;

    // SEAT MANAGEMENT
    private int maxSeats;
    private int seatsBooked;

    // PRICING & DESCRIPTION
    private double ticketPrice;
    private String description;

    // CONSTRUCTOR - CREATES NEW EVENT OBJECT
    public Event(String eventId, String title, String type,
                 String date, String time, String venue,
                 int maxSeats, double ticketPrice, String description) {

        this.eventId = eventId;
        this.title = title;
        this.type = type;
        this.date = date;
        this.time = time;
        this.venue = venue;

        this.maxSeats = maxSeats;

        this.seatsBooked = 0;   // ALWAYS start with 0 seats booked

        this.ticketPrice = ticketPrice;
        this.description = description;
    }

    // BOOK SEAT FOR USER
    public boolean bookSeat() {
        if (seatsBooked >= maxSeats) return false;
        seatsBooked++;
        return true;
    }

    // CANCEL SEAT FOR USER
    public void cancelSeat() {
        if (seatsBooked > 0) seatsBooked--;
    }

    // SEATS LEFT CALCULATOR
    public int seatsLeft() {
        return maxSeats - seatsBooked;
    }

    // GETTER METHODS
    public int getSeatsBooked() { return seatsBooked; }
    public int getMaxSeats()     { return maxSeats; }
    public String getEventId()   { return eventId; }
    public String getTitle()     { return title; }
    public String getType()      { return type; }
    public String getDate()      { return date; }
    public String getTime()      { return time; }
    public String getVenue()     { return venue; }
    public String getDescription() { return description; }
    public double getTicketPrice() { return ticketPrice; }

    // SETTER METHODS
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setVenue(String venue) { this.venue = venue; }
    public void setMaxSeats(int maxSeats) { this.maxSeats = maxSeats; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }
    public void setDescription(String description) { this.description = description; }

    // OBJECT DISPLAY FORMAT
    @Override
    public String toString() {
        return "\n--- Event ---" +
                "\nID: " + eventId +
                "\nTitle: " + title +
                "\nType: " + type +
                "\nDate: " + date +
                "\nTime: " + time +
                "\nVenue: " + venue +
                "\nSeats: " + seatsLeft() + "/" + maxSeats +
                "\nPrice: ₹" + ticketPrice +
                "\nDescription: " + description;
    }
}
