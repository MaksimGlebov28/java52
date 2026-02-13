package lesson1.hw1;

public class Main {
    public static void main(String[] args) {
        //Дано
        System.out.println("Задача 1. Есть одна сторона квадрата,напечатать на консоли его периметр");
        int x = 19;
        //Решение
        int perimetr = x * 4;
        //Ответ
        System.out.println("Ответ - " + perimetr);

        //Дано
        System.out.println("Задача 2. Есть прямоугольник с длинной и шириной, напечатать на консоли его периметр ");
        int a = 10;
        int b = 5;
        //Решение
        int perimetr1 = (a + b) * 2;
        //Ответ
        System.out.println("Ответ - " + perimetr1);

        //Дано
        System.out.println("Задача 3. Есть трапеция с четырьмя сторонами,напечатать на консоли ее периметр");
        int a1 = 4;
        int b1 = 7;
        int c1 = 9;
        int d1 = 1;

        //Решение
        int perimetr2 = a1 + b1 + c1 + d1;
        //Ответ
        System.out.println("Ответ - " + perimetr2);
    }
}
