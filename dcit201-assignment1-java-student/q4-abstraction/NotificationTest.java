// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction - Test Program

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== STUDENT NOTIFICATION SERVICE TEST ===\n");
        
        NotificationService service = new NotificationService();
        
        // Valid SMS (short message)
        service.add(new SmsNotification("0244567890", 
            "Your exam results are ready. Check the portal."));
        
        // Valid SMS (long message - more than 160 characters)
        service.add(new SmsNotification("0201234567", 
            "Dear student, this is a very long message to test the SMS cost calculation. " +
            "It is longer than 160 characters so it should cost more than a single SMS segment. " +
            "Thank you for your attention."));
        
        // Invalid SMS (wrong phone format)
        service.add(new SmsNotification("123456", 
            "This should fail validation."));
        
        // Valid Email
        service.add(new EmailNotification("student@ug.edu.gh", 
            "Your course registration has been confirmed for the semester."));
        
        // Invalid Email (no @ symbol)
        service.add(new EmailNotification("invalidemail.com", 
            "This should fail."));
        
        // Valid Push Notification
        service.add(new PushNotification("tok_abc123xyz456", 
            "New assignment posted in DCIT 201"));
        
        // Invalid Push Notification (token too short)
        service.add(new PushNotification("tok_abc", 
            "This should fail."));
        
        // Send all notifications
        System.out.println("Sending all notifications:");
        System.out.println("=".repeat(70));
        double totalCost = service.sendAll();
        System.out.println("=".repeat(70));
        System.out.printf("\nTotal Cost: GHS %.2f\n", totalCost);
        
        // Schedule all schedulable notifications
        service.scheduleAll("2027-02-15 10:00 AM");
        
        // Test that we cannot instantiate Notification directly
        System.out.println("\n\nTesting direct instantiation of Notification:");
        System.out.println("If you uncomment the following line, you'll get a compiler error:");
        System.out.println("// Notification n = new Notification(\"test\", \"message\");");
        System.out.println("Error: Notification is abstract; cannot be instantiated");
    }
}
