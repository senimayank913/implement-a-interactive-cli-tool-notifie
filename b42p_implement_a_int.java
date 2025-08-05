import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class b42p_implement_a_int {
    private static List<String> notificationList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("Notifier CLI Tool");
            System.out.println("1. Add notification");
            System.out.println("2. View notifications");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    addNotification();
                    break;
                case 2:
                    viewNotifications();
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please choose a valid option.");
            }
        }
    }

    private static void addNotification() {
        System.out.print("Enter your notification: ");
        String notification = scanner.next();
        notificationList.add(notification);
        System.out.println("Notification added successfully!");
    }

    private static void viewNotifications() {
        if (notificationList.isEmpty()) {
            System.out.println("No notifications available.");
        } else {
            System.out.println("Notifications:");
            for (String notification : notificationList) {
                System.out.println(notification);
            }
        }
    }
}