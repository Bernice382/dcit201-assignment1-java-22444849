

/*
Name: Bernice Ganyo
Student ID: 22444849
Question 4: Abstraction
*/

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Hello, this is a test SMS notification."
        );

        Notification longSms = new SmsNotification(
                "0551234567",
                "This is a very long SMS message designed to exceed one hundred and sixty characters. It demonstrates how the notification service calculates the cost for messages that require more than one SMS part."
        );

        Notification email = new EmailNotification(
                "student@example.com",
                "Your assignment has been received."
        );

        Notification push = new PushNotification(
                "tok_12345678",
                "You have a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-29 10:00 AM");
    }
}
