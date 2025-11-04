// Arquivo: Main.java
package view;

import model.*;

public class Main {

    public static void main(String[] args) {

       
        NotificationSender emailSender = new EmailSender();
        NotificationService notificationServiceEmail = new NotificationService(emailSender);

       
        notificationServiceEmail.notifyUser("Seu código de acesso é @eac82");

       
        NotificationSender smsSender = new SMSSender();
        NotificationService notificationServiceSMS = new NotificationService(smsSender);

       
        notificationServiceSMS.notifyUser("Seu código de acesso é @eac82");
    }
}
