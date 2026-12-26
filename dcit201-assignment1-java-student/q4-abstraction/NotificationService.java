// Name: Kumi Kingsford
// Student ID: 22482205
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications;
    
    public NotificationService() {
        this.notifications = new ArrayList<>();
    }
    
    public void add(Notification notification) {
        notifications.add(notification);
    }
    
    public double sendAll() {
        double totalCost = 0.0;
        
        for (Notification notification : notifications) {
            String result = notification.send();
            System.out.println(result);
            
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }
        
        return totalCost;
    }
    
    public void scheduleAll(String dateTime) {
        System.out.println("\nScheduling notifications for " + dateTime + ":");
        System.out.println("-".repeat(70));
        
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable) {
                Schedulable schedulable = (Schedulable) notification;
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
