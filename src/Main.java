import model.CorporateTicket;
import model.FerryTicket;
import model.PromoCode;
import model.UserTicket;
import notification.NotificationService;
import notification.impl.EmailNotification;
import notification.impl.SmsNotification;
import terminal.FerryTerminal;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Шаг 1. Терминал с SMS-уведомлениями ===\n");

        // Внедряем SMS-сервис через конструктор (Dependency Injection)
        NotificationService smsService = new SmsNotification();
        FerryTerminal smsTerminal = new FerryTerminal(smsService);

        // Оформляем билет физ. лица и проводим оплату
        FerryTicket userTicket = new UserTicket("Александр", 3000.0, "С легковым авто");
        double userPrice = userTicket.calculateFinalPrice();
        smsTerminal.processPayment(userTicket, "+79991234567", userPrice);

        System.out.println("\n=== Шаг 2. Терминал с Email-уведомлениями ===\n");

        // Тот же класс терминала, но с другой стратегией уведомлений
        NotificationService emailService = new EmailNotification();
        FerryTerminal emailTerminal = new FerryTerminal(emailService);

        // Оформляем корпоративный билет на 5 лицензий (мест сотрудников)
        FerryTicket corpTicket =
                new CorporateTicket("ООО «Волга-Тур»", 3000.0, "Пешеход", 5);
        double corpPrice = corpTicket.calculateFinalPrice();
        emailTerminal.processPayment(corpTicket, "office@volga-tour.ru", corpPrice);

        System.out.println("\n=== Шаг 3. Глобальная статистика ===");

        // Статика общая для обоих терминалов
        FerryTerminal.printGlobalStats();

        System.out.println("\n=== Шаг 4. Проверки некорректных данных ===\n");

        // 1) Некорректный email (нет '@' и точки)
        emailTerminal.processPayment(
                new UserTicket("Иван", 2000.0), "ivan-mail.ru", 2000.0);

        // 2) Некорректный номер (не начинается с +7/8 и слишком короткий)
        smsTerminal.processPayment(
                new UserTicket("Дмитрий", 2000.0), "12345", 2000.0);

        // 3) Базовая цена <= 0: принудительно ставится минимальная (100.0)
        FerryTicket brokenPrice = new UserTicket("Мария", -500.0);
        System.out.printf("Исправленная базовая цена: %.2f руб.%n",
                brokenPrice.getBasePrice());

        // 4) Количество лицензий < 1: исправляется на 1
        CorporateTicket brokenLicenses =
                new CorporateTicket("ООО «Ромашка»", 3000.0, "Пешеход", 0);
        System.out.println("Исправленное количество лицензий: "
                + brokenLicenses.getActiveLicensesCount());

        // 5) Промокоды: физ. лицу — скидка, корпорации — предупреждение
        PromoCode promo = new PromoCode("FERRY10", 10.0);
        System.out.printf("Цена физ. лица с промокодом %s: %.2f руб.%n",
                promo.getCode(), userTicket.calculateFinalPrice(promo));
        corpTicket.calculateFinalPrice(promo);

        FerryTerminal.printGlobalStats();
    }
}
