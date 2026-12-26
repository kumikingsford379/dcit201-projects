// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    
    @Override
    public String getChannel() {
        return "Email";
    }
    
    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        }
        
        int atIndex = email.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        
        int dotIndex = email.indexOf('.', atIndex);
        return dotIndex > atIndex;
    }
    
    @Override
    public double getCost() {
        return 0.0; // Email is free
    }
    
    @Override
    public String schedule(String dateTime) {
        return String.format("Email to %s scheduled for %s", getRecipient(), dateTime);
    }
}
