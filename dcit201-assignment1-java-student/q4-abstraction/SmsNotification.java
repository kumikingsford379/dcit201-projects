// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
    
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }
    
    @Override
    public String getChannel() {
        return "SMS";
    }
    
    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.length() == 10 && 
               phone.startsWith("0") && phone.matches("\\d{10}");
    }
    
    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int segments = (int) Math.ceil(messageLength / 160.0);
        return segments * 0.05;
    }
    
    @Override
    public String schedule(String dateTime) {
        return String.format("SMS to %s scheduled for %s", getRecipient(), dateTime);
    }
}
