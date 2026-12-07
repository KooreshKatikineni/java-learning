
import java.util.Scanner;

public class TicketIntake {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            String title;

            while (true) {
                System.out.print("\nEnter ticket title (or quit): ");
                title = scanner.nextLine().trim();

                if (title.equalsIgnoreCase("quit")) {
                    System.out.println("Exiting Ticket Intake...");
                    scanner.close();
                    return;
                }

                if (!title.isEmpty()) {
                    break;
                }
                System.out.println("Title cannot be empty. Try again.");
            }
            String priority;

            while (true) {
                System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
                priority = scanner.nextLine().trim();

                if (priority.equalsIgnoreCase("LOW")
                        || priority.equalsIgnoreCase("MEDIUM")
                        || priority.equalsIgnoreCase("HIGH")) {

                    break;
                }
                System.out.println("Invalid priority. Please try again.");
            }

            System.out.println("\n--- Ticket Summary ---");
            System.out.println("Title: " + title);
            System.out.println("Priority: " + priority.toUpperCase());
        }
    }
}
