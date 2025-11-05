package Model;

public class Payment {

    // PROCESS PAYMENT (SIMULATED)
    // User selects any method and payment is considered successful
    public static boolean processPayment(double amount, String mode) {

        // PAYMENT START
        System.out.println("\nProcessing payment of ₹" + amount + " via " + mode + "...");

        try { Thread.sleep(500); }
        catch (InterruptedException e) {}

        // PAYMENT SUCCESS (NO REAL PAYMENT)
        System.out.println("Payment successful.");

        return true;  // ALWAYS return success
    }
}
