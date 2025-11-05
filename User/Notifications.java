package User;

/**
 * Simple async notification system for user-side messages.
 * Sends non-blocking console notifications using a separate thread.
 */
public class Notifications {

    public static void sendNotification(String msg) {

        // Run notification asynchronously
        new Thread(() -> {
            try {
                // Small delay for more natural real-time effect
                Thread.sleep(500);
            } catch (InterruptedException ignored) {}

            // Print notification
            System.out.println("[NOTIFICATION] " + msg);
        }).start();
    }
}
