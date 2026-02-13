package lesson9.hm9;

public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int year, int basePrice) {
        super("Мотоцикл", brand, year, basePrice);
    }

    public void doWheelie() {
        System.out.println(brand + " выполняет трюк!");
    }

    @Override
    public void displayInfo() {
        System.out.println("Только при включенном дисплее мотоцикл поедет дальше");
    }

    @Override
    public void startEngine() {
        System.out.println("Мотоцикл " + brand + " заводится с пол оборота");
    }
}



