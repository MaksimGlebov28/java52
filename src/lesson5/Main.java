package lesson5;

public class Main {
    public static void main(String[] args) {
        //Тестируем метод подсчета периметра треугольника с выводом в консоль без возврата значения
        MathUtils.calculateTrianglePerimeterAndPrint(14, 56, 75);

        //Тестируем метод подсчета треугольника, который возвращает периметр в место вызова
        int a = 45;
        int b = 15;
        int c = 56;

        int perimeter = MathUtils.calculateTrianglePerimeter(a ,b, c);
        System.out.println("Периметр треугольника - " + perimeter);
    }
}
