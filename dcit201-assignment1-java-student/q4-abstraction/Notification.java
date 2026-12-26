// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;
    
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getMessage() {
        return message;
    }
    
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();
    
    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] Failed to send to %s: Invalid recipient", 
                               getChannel(), recipient);
        }
        
        String messagePreview = message;
        if (message.length() > 30) {
            messagePreview = message.substring(0, 30) + "...";
        }
        
        return String.format("[%s] To: %s | Message: %s | Cost: GHS %.2f",
                           getChannel(), recipient, messagePreview, getCost());
    }
}
