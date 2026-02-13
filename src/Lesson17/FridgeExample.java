package Lesson17;

public class FridgeExample {
    public static void main(String[] args) {
        Fridge fridge = new Fridge();
        fridge.addProduct("Банан", 200);
        fridge.addProduct("Масло", 500);
        fridge.addProduct("Банан", 400);
        fridge.addProduct("Йогурт", 150);
        fridge.addProduct("Колбаса", 1000);
        fridge.addProduct("Молоко", 1000);

        System.out.println("\nВывести все продукты (название + вес) по алфавиту от Я до А");
        fridge.printAllProductsFromZToA();
        String firstToFinish = fridge.getFirstProductToFinish();
        System.out.println("\nПродукт, который закончится первым: " + firstToFinish);
        fridge.getProductsWithMaxWeight(fridge);
        fridge.printProductsByWeightDesc();
        fridge.printAllProducts();


        System.out.println("Общий вес всех продуктов: " + fridge.getTotalWeight() + " г\n");
        System.out.println("Вес масла: " + fridge.getProductWeight("Масло") + " г");
        System.out.println("Вес банана: " + fridge.getProductWeight("Банан") + " г");
        System.out.println("Вес йогурта: " + fridge.getProductWeight("Йогурт") + " г");
        System.out.println("Вес колбасы: " + fridge.getProductWeight("Колбаса") + " г\n");

        fridge.takeProduct("Банан", 200);
        fridge.takeProduct("Банан", 400);
        fridge.takeProduct("Йогурт", 150);
        fridge.takeProduct("Сосиски", 1000);
    }
}




