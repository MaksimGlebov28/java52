package lesson3.hw3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Есть маcсив чисел от 1 до 30. Выводить в консоль все четные числа, кроме 6,10,14." +
                "Как только цикл дойдет до 23, остановить код и написать в консоль \"достигуто целевое число !\" .");
        int[] numbers = new int[30];
        for (int index = 0; index < numbers.length; index++) {
            numbers[index] = index + 1;
        }
        for (int number : numbers) {
            if (number == 23) {
                System.out.println("\nДостигнуто целевое число!");
                break;
            }
            if (number % 2 == 0 && number != 6 && number != 10 && number != 14) {
                System.out.println(number);
            }
        }

        System.out.println("\nЗадача 2*. Вывести предложение \"Я Java разработчик\"наоборот (задом наперед)" +
                " в одну строку ");
        String str = "Я Java разработчик";
        char[] chars = str.toCharArray();
        for (int index = chars.length - 1; index >= 0; index--) {
            System.out.print(chars[index]);
        }
    }
}
