/*
 * Name: Ntremah Pince Obeng
 * Student ID: 2248046
 * Question: 4-Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();
        Notification sms = new SmsNotification("0241234567", "Your account has been credited successfully. Thank you for using our service.");
        Notification email = new EmailNotification("student@example.com", "Your examination results are now available. Please log in to your student portal.");
        Notification push = new PushNotification("tok_12345678", "You have received a new notification.");
        Notification invalidSms = new SmsNotification("12345", "This notification has an invalid phone number.");
        Notification longSms = new SmsNotification("0551234567", "This is a very long SMS message that contains more than one hundred and sixty characters. It is used to test how the system calculates the cost of sending longer SMS messages.");

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", totalCost);

        service.scheduleAll("2026-12-25 10:00 AM");

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
