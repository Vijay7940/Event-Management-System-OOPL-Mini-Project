package CoreSystem;

public class NotificationThread extends Thread {

    // MESSAGE TO BE DISPLAYED AS NOTIFICATION
    private String message;

    // CONSTRUCTOR: stores notification message
    public NotificationThread(String message) {
        this.message = message;
    }

    // THREAD EXECUTION LOGIC
    // Runs in background without stopping the main program
    @Override
    public void run() {
        try {
            Thread.sleep(300);     // DELAY FOR REALISTIC NOTIFICATION EFFECT
        } catch (InterruptedException ignored) {}

        // NOTIFICATION DISPLAY FORMAT
        System.out.println("\nNotification: " + message);
    }

    // STATIC UTILITY METHOD
    // Called directly without creating object
    // Starts notification thread asynchronously
    public static void sendAsync(String msg) {
        new NotificationThread(msg).start();
    }
}
