package lesson5;

import java.util.Scanner;

public class FigurePerimeterCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор периметров.");
        boolean isNeedContinue = true;
        while (isNeedContinue) {
            System.out.println("\nВыберете фигуру, по которой вы хотите посчитать периметр:\n ");
            System.out.println("1 - треугольник");
            System.out.println("2 - квадрат");
            System.out.println("3 - круг");
            System.out.println("4 - трапеция");
            System.out.println("5 - овал");
            System.out.println("0 - Выход из программы");

            //Scanner - java класс, который имеете функционал работы с консолью на чтение и запись
            //Есть 2 режима, режим указывается при создании
            // - IN - читаем из консоли
            // - OUT - пишем в консоль

            Scanner scanner = new Scanner(System.in);
            int userChoice = scanner.nextInt();

            if (userChoice == 1) {
                System.out.println("Введите сторону а");
                int a = scanner.nextInt();
                System.out.println("Введите сторону b");
                int b = scanner.nextInt();
                System.out.println("Введите сторону с");
                int c = scanner.nextInt();
                int perimeter = MathUtils.calculateTrianglePerimeter(a, b, c);
                System.out.println("Периметр треугольника равен " + perimeter);
                //todo реализовать подсчет периметра треугольника
            } else if (userChoice == 2) {
                System.out.println("Введите сторону a");
                int a = scanner.nextInt();
                System.out.println("Введите сторону b");
                int b = scanner.nextInt();
                System.out.println("Введите сторону c");
                int c = scanner.nextInt();
                System.out.println("Введите сторону d");
                int d = scanner.nextInt();
                int perimeterSquare = MathUtils.calculateSquarePerimeter(a, b, c, d);
                System.out.println("Периметр квадрата равен:\n " + perimeterSquare);
            } else if (userChoice == 3) {
                System.out.println("Введите радиус круга");
                int r = scanner.nextInt();
                double perimeter = MathUtils.calculateCirclePerimeter(r);
                double rounded = Math.round(perimeter * 100.0) / 100.0;
                System.out.println("Периметр круга равен:\n " + rounded);
            } else if (userChoice == 4) {
                System.out.println("ведите сторону a");
                int a = scanner.nextInt();
                System.out.println("Введите сторону b");
                int b = scanner.nextInt();
                System.out.println("Введите сторону c");
                int c = scanner.nextInt();
                System.out.println("Введите сторону d");
                int d = scanner.nextInt();
                int perimeterSquare = MathUtils.calculateTrapezoidPerimeter(a, b, c, d);
                System.out.println("Периметр трапеции равен:\n " + perimeterSquare);
            } else if (userChoice == 5) {
                System.out.println("Введите полуось a");
                int a = scanner.nextInt();
                System.out.println("Введите полуось b");
                int b = scanner.nextInt();
                double perimeter = MathUtils.calculateOvalPerimeter(a, b);
                double rounded = Math.round(perimeter * 100.0) / 100.0;
                System.out.println("Периметр овала равен:\n " + rounded);
            } else if (userChoice == 0) {
                isNeedContinue = false;
            } else {
                System.out.println("Такого пункта меню пока нет! Выберите фигуру из списка.");
            }
        }
        System.out.println("Спасибо,что воспользовались программой,возвращайтесь.");
    }
}
