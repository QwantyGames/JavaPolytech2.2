package notification.impl;

import notification.NotificationService;

/**
 * Отправка уведомлений по SMS.
 */
public class SmsNotification implements NotificationService {

    private static final int MIN_PHONE_LENGTH = 11;

    @Override
    public void sendNotification(String message, String recipient) {
        // Проверка "на лету": номер начинается с +7 или 8 и не короче 11 символов
        if (!isValidPhone(recipient)) {
            System.out.println("[WARNING] Некорректный номер '" + recipient
                    + "': номер должен начинаться с '+7' или '8' и содержать не менее "
                    + MIN_PHONE_LENGTH + " символов. SMS не отправлено.");
            return;
        }
        System.out.println("[SMS] На номер " + recipient
                + " отправлено сообщение: " + message);
    }

    private boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        boolean validPrefix = phone.startsWith("+7") || phone.startsWith("8");
        return validPrefix && phone.length() >= MIN_PHONE_LENGTH;
    }
}
