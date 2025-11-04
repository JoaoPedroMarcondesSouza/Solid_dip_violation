package model;

public class SMSSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println(String.format("Mensagem enviada por SMS:\n%s\n", message));
    }
}
