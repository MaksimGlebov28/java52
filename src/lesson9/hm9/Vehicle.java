package lesson9.hm9;

import java.util.Objects;

public class Vehicle {
    protected final String type;
    protected String brand;
    protected int year;
    protected int basePrice;

    public Vehicle(String type, String brand, int year, int basePrice) {
        this.type = type;
        this.brand = brand;
        this.year = year;
        this.basePrice = basePrice;
    }

    public void startEngine() {
    }

    public void displayInfo() {

    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return year == vehicle.year && Double.compare(basePrice, vehicle.basePrice) == 0 && Objects.equals(type, vehicle.type) && Objects.equals(brand, vehicle.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, brand, year, basePrice);
    }

    @Override
    public String toString() {
        return String.format("\n%s.\nЭто(этот) %s, ее(его) возраст - %d лет, еe(его) начальная стоимость - %s", type, brand, year, basePrice);
    }
}