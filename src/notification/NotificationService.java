package notification;

/**
 * Архитектурный контракт сервиса уведомлений.
 * Система учета (FerryTerminal) зависит только от этого интерфейса,
 * а не от конкретного способа отправки (инверсия зависимостей).
 */
public interface NotificationService {

    void sendNotification(String message, String recipient);
}
