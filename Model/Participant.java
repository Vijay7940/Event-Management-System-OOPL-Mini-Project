package Model;

public class Participant {

    private String name;        // Participant full name
    private String email;       // Email address (used for sending PDF ticket)
    private String idNumber;    // PRN / Student ID
    private String ticketType;  // Student / Professional

    public Participant(String name, String email, String idNumber, String ticketType) {
        this.name = name;
        this.email = email;
        this.idNumber = idNumber;
        this.ticketType = ticketType;
    }

    // GETTERS
    public String getName() { return name; }

    public String getEmail() { return email; }

    public String getIdNumber() { return idNumber; }

    public String getTicketType() { return ticketType; }

    // OBJECT DISPLAY FORMAT
    @Override
    public String toString() {
        return name + " (" + idNumber + ") - " + email + " [" + ticketType + "]";
    }
}
