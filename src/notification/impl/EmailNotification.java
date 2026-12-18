package notification.impl;

import notification.NotificationService;

/**
 * Отправка уведомлений по электронной почте.
 */
public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        // Проверка "на лету": адрес должен содержать '@' и точку
        if (!isValidEmail(recipient)) {
            System.out.println("[WARNING] Некорректный email '" + recipient
                    + "': адрес должен содержать '@' и '.'. Письмо не отправлено.");
            return;
        }
        System.out.println("[EMAIL] На адрес " + recipient
                + " отправлено письмо: " + message);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
