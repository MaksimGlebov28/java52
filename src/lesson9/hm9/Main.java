package lesson9.hm9;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5.0);
        shapes[1] = new Rectangle(4.0, 6.0);
        shapes[2] = new Triangle(3.0, 4.0);

        for (Shape shape : shapes) {
            shape.calculateArea();
            System.out.println("Площадь " + shape.getClass().getSimpleName() + ": "
                    + String.format("%.2f", shape.calculateArea()));
        }

        System.out.println("\nДемонстрация полиморфизма\n");

        Shape circle = new Circle(7.0);
        Shape rectangle = new Rectangle(5.0, 10.0);
        Shape triangle = new Triangle(6.0, 8.0);

        System.out.println("Площадь круга с радиусом 7: " +
                String.format("%.2f", circle.calculateArea()));
        System.out.println("Площадь прямоугольника 5x10: " +
                String.format("%.2f", rectangle.calculateArea()));
        System.out.println("Площадь треугольника с основанием 6 и высотой 8: " +
                String.format("%.2f", triangle.calculateArea()));
    }
}