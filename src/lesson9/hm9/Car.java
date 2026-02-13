package lesson9.hm9;

import java.util.Objects;

public class Car extends Vehicle {

    public Car(String brand, int year, int basePrice) {
        super("Автомобиль", brand, year, basePrice);
    }

    public void enableCruiseControl() {
        System.out.println("В " + brand + " включил круиз-контроль");
    }

    @Override
    public void startEngine() {
        System.out.println("Автомобиль  " + brand + " завелся с помощью ключа ");
    }

    @Override
    public void displayInfo() {
        System.out.println("В машине стоит дорогой информационный дисплей");
    }
}
