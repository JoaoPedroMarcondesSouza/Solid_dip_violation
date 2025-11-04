package model;

public class NotificationService {

    private NotificationSender notificationSender;

    
    public NotificationService(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

   
    public void notifyUser(String message) {
        notificationSender.sendNotification(message);
    }
}
