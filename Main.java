import java.io.Console;
import java.util.*;
import Model.Event;
import Model.Ticket;
import Admin.*;
import User.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Event> events = new HashMap<>();
        Map<String, Ticket> tickets = new HashMap<>();

        System.out.println("Welcome to Event Management System");

        while (true) {
            System.out.println("\n1. Admin\n2. User\n3. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {

                // Admin login before showing menu
                if (adminLogin()) {
                    boolean adminBack = false;

                    while (!adminBack) {
                        try { Thread.sleep(350); } catch (Exception ignored) {}
                        System.out.println("\nAdmin Menu: \n1.Create \n2.Update \n3.Delete \n4.View All \n5.Back");
                        System.out.print("Choice: ");
                        String ac = sc.nextLine();

                        switch (ac) {
                            case "1":
                                // Event creation with duplicate check support
                                Event e = CreateEvent.create(sc, events);
                                if (e != null) {
                                    events.put(e.getEventId(), e);
                                }
                                break;

                            case "2":
                                UpdateEvent.update(events, sc);
                                break;

                            case "3":
                                System.out.print("Enter Event ID to delete: ");
                                String id = sc.nextLine();
                                DeleteEvent.delete(events, id);
                                break;

                            case "4":
                                ViewAllEvents.displayAll(events);
                                break;

                            case "5":
                                adminBack = true;
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }
                    }
                }
            }

            else if (choice.equals("2")) {
                boolean userBack = false;

                while (!userBack) {
                    try { Thread.sleep(350); } catch (Exception ignored) {}
                    System.out.println("\nUser Menu: \n1.View Events \n2.Register \n3.Book/Cancel/View Tickets \n4.Back");
                    System.out.print("Choice: ");
                    String uc = sc.nextLine();

                    switch (uc) {
                        case "1":
                            ViewEvents.show(events);
                            break;

                        case "2":
                            RegisterEvent.register(events, tickets, sc);
                            break;

                        case "3":
                            BookCancelTicket.manage(events, tickets, sc);
                            break;

                        case "4":
                            userBack = true;
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }

            else if (choice.equals("3")) {
                System.out.println("Exiting...");
                sc.close();
                return;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
    }

    // Admin Login Function (Password hidden in console, visible in IDE)
    public static boolean adminLogin() {
        String adminUser = "pccoe";
        String adminPass = "1234";

        Scanner sc = new Scanner(System.in);
        Console console = System.console();

        System.out.println("\n=== Admin Login ===");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        String password;

        if (console != null) {
            char[] passArray = console.readPassword("Enter password: ");
            password = new String(passArray);

            // clear array from memory
            Arrays.fill(passArray, ' ');
        } else {
            System.out.println("Warning: Running inside IDE — password cannot be hidden.");
            System.out.print("Enter password: ");
            password = sc.nextLine();
        }

        if (username.equals(adminUser) && password.equals(adminPass)) {
            System.out.println("\nLogin successful!");
            return true;
        } else {
            System.out.println("\nInvalid username or password!");
            return false;
        }
    }
}
