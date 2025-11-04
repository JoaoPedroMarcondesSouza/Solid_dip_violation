package model;

public class EmailSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println(String.format("Mensagem enviada para o e-mail do usuário:\n%s\n", message));
    }
}
