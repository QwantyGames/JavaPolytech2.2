package model;

/**
 * Абстрактный базовый класс билета на паром (аналог Subscription).
 * Задает общую структуру, но делегирует расчет стоимости наследникам:
 * общих правил расчета для всех типов билетов больше нет.
 */
public abstract class FerryTicket {

    private static final double MIN_BASE_PRICE = 100.0;

    private final String passengerName;
    private double basePrice;
    private String ticketType;

    public FerryTicket(String passengerName, double basePrice, String ticketType) {
        if (passengerName == null || passengerName.isBlank()) {
            throw new IllegalArgumentException("Введите имя пассажира");
        }
        this.passengerName = passengerName;
        setBasePrice(basePrice);
        setTicketType(ticketType);
    }

    public FerryTicket(String passengerName, double basePrice) {
        this(passengerName, basePrice, "Пешеход");
    }

    /**
     * Абстрактный метод расчета стоимости.
     * Каждый тип билета обязан реализовать его по-своему.
     */
    public abstract double calculateFinalPrice();

    /**
     * Расчет с промокодом. По умолчанию скидка применяется к цене билета.
     * В CorporateTicket метод переопределен: корпорациям скидки не положены.
     */
    public double calculateFinalPrice(PromoCode promoCode) {
        if (promoCode == null) {
            return calculateFinalPrice();
        }
        return calculateFinalPrice() * (1 - promoCode.getDiscountPercent() / 100.0);
    }

    /**
     * Тарифный коэффициент типа билета. Общий для наследников,
     * чтобы не дублировать switch в каждом классе.
     */
    protected double getTariffCoefficient() {
        return switch (ticketType) {
            case "Пешеход" -> 1.0;
            case "С мотоциклом" -> 2.0;
            case "С легковым авто" -> 3.5;
            default -> {
                // Лог-предупреждение для администратора вместо "тихой" единицы
                System.out.println("[ADMIN LOG] Неизвестный тип билета '" + ticketType
                        + "'. Применен базовый коэффициент 1.0. Проверьте данные в системе.");
                yield 1.0;
            }
        };
    }

    // Геттеры
    public String getPassengerName() {
        return passengerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTicketType() {
        return ticketType;
    }

    // Сеттеры с проверками "на лету"
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("[WARNING] Базовая цена не может быть меньше или равна нулю ("
                    + basePrice + "). Принудительно установлена минимальная цена "
                    + MIN_BASE_PRICE + " руб.");
            this.basePrice = MIN_BASE_PRICE;
            return;
        }
        this.basePrice = basePrice;
    }

    public void setTicketType(String ticketType) {
        if (ticketType == null) {
            System.out.println("[WARNING] Тип билета не задан. Установлен тип 'Пешеход'.");
            this.ticketType = "Пешеход";
            return;
        }
        switch (ticketType) {
            case "Пешеход", "С мотоциклом", "С легковым авто" ->
                    this.ticketType = ticketType;
            default -> {
                System.out.println("[WARNING] Неверный тип билета '" + ticketType
                        + "'. Установлен тип 'Пешеход'.");
                this.ticketType = "Пешеход";
            }
        }
    }
}
