package lesson9.hm9;

public class Truck extends Vehicle {

    public Truck(String brand, int year, int basePrice) {
        super("Грузовик", brand, year, basePrice);
    }

    public void loadCargo() {
        System.out.println(brand + " загружен грузом");
    }

    @Override
    public void startEngine() {
        System.out.println("Грузовик " + brand + " завелся с пневматическим стартером");
    }

    @Override
    public void displayInfo() {
        System.out.println("В грузовике " + brand + " есть большая панель управления");
    }
}



