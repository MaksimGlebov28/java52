package lesson9.hm9;


public class MainVehicle {
    public static void main(String[] args) {
        Car car = new Car("Mazda", 5, 1000000);
        car.startEngine();
        car.displayInfo();
        car.enableCruiseControl();
        System.out.println(car + "\n");

        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 3, 4000000);
        motorcycle.startEngine();
        motorcycle.displayInfo();
        motorcycle.doWheelie();
        System.out.println(motorcycle);

        Truck truck = new Truck("Volvo", 1, 2500000);
        truck.startEngine();
        truck.displayInfo();
        truck.loadCargo();
        System.out.println(truck + "\n");

        System.out.println("Работаем с автотранспортом пакетно");
        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            vehicle.startEngine();
            vehicle.displayInfo();
            System.out.println();

            if (vehicle instanceof Car) {
                Car carFromArray = (Car) vehicle;
                carFromArray.enableCruiseControl();
            }

            if (vehicle instanceof Motorcycle) {
                Motorcycle motorcycleFromArray = (Motorcycle) vehicle;
                motorcycleFromArray.doWheelie();
            }

            if (vehicle instanceof Truck) {
                Truck truckFromArray = (Truck) vehicle;
                truckFromArray.loadCargo();
            }
        }
    }
}
