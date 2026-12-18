package model;

/**
 * Корпоративный билет для юридических лиц (аналог CorporateSubscription).
 * Стоимость зависит от количества оплаченных мест для сотрудников.
 */
public class CorporateTicket extends FerryTicket {

    private final int activeLicensesCount; // количество мест для сотрудников

    public CorporateTicket(String companyName, double basePrice,
                           String ticketType, int activeLicensesCount) {
        super(companyName, basePrice, ticketType);

        // Проверка "на лету": лицензий не может быть меньше одной
        if (activeLicensesCount < 1) {
            System.out.println("[WARNING] Количество лицензий не может быть меньше 1 ("
                    + activeLicensesCount + "). Установлено значение 1.");
            activeLicensesCount = 1;
        }
        this.activeLicensesCount = activeLicensesCount;
    }

    /**
     * Формула: (Базовая цена * коэффициент тарифа) * activeLicensesCount.
     */
    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * getTariffCoefficient() * activeLicensesCount;
    }

    /**
     * Корпорациям промокоды не применяются:
     * выдаем предупреждение и возвращаем стандартную цену.
     */
    @Override
    public double calculateFinalPrice(PromoCode promoCode) {
        System.out.println("[WARNING] Промокоды не применяются к корпоративным билетам. "
                + "Возвращена стандартная цена.");
        return calculateFinalPrice();
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }
}
