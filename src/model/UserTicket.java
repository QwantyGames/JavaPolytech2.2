package model;

/**
 * Билет физического лица (аналог UserSubscription).
 * Расчет аналогичен ЛР №1: базовая цена * коэффициент тарифа.
 */
public class UserTicket extends FerryTicket {

    private static final double LONG_CAR_LENGTH = 5.0;
    private static final double LONG_CAR_MULTIPLIER = 1.5;

    private CarPlace appliedOption = null;

    public UserTicket(String passengerName, double basePrice) {
        super(passengerName, basePrice, "Пешеход");
    }

    public UserTicket(String passengerName, double basePrice, String ticketType) {
        super(passengerName, basePrice, ticketType);
    }

    /**
     * Переопределение абстрактного метода родителя:
     * цена физ. лица = базовая цена * коэффициент тарифа.
     */
    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * getTariffCoefficient();
    }

    // Перегрузка №1 (из ЛР №1): добавление места для автомобиля
    public double calculateFinalPrice(CarPlace option) {
        this.appliedOption = option;

        if (option == null) {
            return calculateFinalPrice();
        }

        return calculateFinalPrice() + option.getPrice();
    }

    // Перегрузка №2 (из ЛР №1): добавление транспортного средства
    public double addVehicle(CarPlace c) {
        return calculateFinalPrice(c);
    }

    // Перегрузка №3 (из ЛР №1): добавление автомобиля с учетом длины
    public double addVehicle(CarPlace c, double length) {
        if (c == null) {
            throw new IllegalArgumentException("Место для автомобиля не задано");
        }
        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Длина автомобиля должна быть положительной");
        }

        this.appliedOption = c;

        double vehiclePrice = c.getPrice();
        if (length > LONG_CAR_LENGTH) {
            vehiclePrice *= LONG_CAR_MULTIPLIER;
        }

        return calculateFinalPrice() + vehiclePrice;
    }

    public CarPlace getAppliedOption() {
        return appliedOption;
    }
}
