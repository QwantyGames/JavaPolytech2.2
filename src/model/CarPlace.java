package model;

/**
 * Дополнительная услуга: место для автомобиля на пароме.
 * Перенесена из ЛР №1 без изменений логики.
 */
public class CarPlace {
    private final String name;
    private double price;

    public CarPlace(String name, double price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }

        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.price = price;
    }
}
