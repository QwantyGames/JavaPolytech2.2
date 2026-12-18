package terminal;

import model.FerryTicket;
import notification.NotificationService;

/**
 * Класс бизнес-логики / сервисный слой (аналог Billing).
 * Больше не состоит только из статических методов — это полноценный объект,
 * которому сервис уведомлений внедряется "снаружи" через конструктор
 * (паттерн Dependency Injection, принцип слабой связанности).
 *
 * Класс ничего не знает про конкретные Email/SMS — только про интерфейс
 * NotificationService. Прямое создание new EmailNotification() внутри
 * этого класса было бы нарушением слабой связанности.
 */
public class FerryTerminal {

    // Глобальная статистика (статика сохраняется из ЛР №1)
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Поле имеет тип ИНТЕРФЕЙСА
    private final NotificationService notificationService;

    /**
     * Конструктор принимает ЛЮБУЮ реализацию NotificationService.
     */
    public FerryTerminal(NotificationService notificationService) {
        if (notificationService == null) {
            throw new IllegalArgumentException("Сервис уведомлений не задан");
        }
        this.notificationService = notificationService;
    }

    /**
     * Регистрация оплаты: увеличивает глобальную статику
     * и отправляет чек пользователю через внедренный сервис.
     * Работает с абстракцией FerryTicket благодаря полиморфизму.
     */
    public void processPayment(FerryTicket ticket, String contact, double finalPrice) {
        if (ticket == null) {
            throw new IllegalArgumentException("Билет не задан");
        }
        if (finalPrice < 0) {
            throw new IllegalArgumentException(
                    "Сумма оплаты не может быть отрицательной");
        }

        totalOrdersCount++;
        totalRevenue += finalPrice;

        String message = String.format(
                "Оплачен билет '%s' (%s). Списано: %.2f руб.",
                ticket.getTicketType(), ticket.getPassengerName(), finalPrice);

        notificationService.sendNotification(message, contact);
    }

    // Фиксация оплаты без уведомления (сохранена из ЛР №1)
    public static void registerPayment(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Сумма оплаты не может быть отрицательной");
        }
        totalOrdersCount++;
        totalRevenue += amount;
    }

    // Геттеры статистики
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Вывод статистики
    public static void printGlobalStats() {
        System.out.println("\n========== СТАТИСТИКА ПАРОМНОГО ТЕРМИНАЛА ==========");
        System.out.println("Количество оплаченных билетов: " + getTotalOrdersCount());
        System.out.printf("Общая выручка: %.2f руб.%n", getTotalRevenue());
        System.out.println("====================================================");
    }
}
