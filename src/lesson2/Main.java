package lesson2;

import java.lang.module.FindException;
import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Есть ширина и длинна стола,есть ширина и длинна комнаты,сколько таких столов" +
                " влезет в эту комнату?");
        double widthOfTable = 154.4;
        double lengthOfTable = 200.86;
        double widthOfRoom = 2004.54;
        double lengthOfRoom = 3154.54;

        double areaOfTable = widthOfTable * lengthOfTable;
        double areaOfRoom = widthOfRoom * lengthOfRoom;

        int quantityOfTable = (int) (areaOfRoom / areaOfTable);
        System.out.println("В комнату влезет: " + quantityOfTable + " стола.");

        System.out.println("\nЗадача 2. Есть 3 стороны треугольника,нужно вывести разносторонний,равносторонний " +
                "или равнобедренный этот треугольник.");
        int a = 11;
        int b = 11;
        int c = 11;

        //&& - и
        //|| или
        ///n - перенос строки

        if (a == b && b == c && c == a) {
            System.out.println("Треугольник равносторонний");
        } else if (a == b || b == c || c == a) {
            System.out.println("Треугольник равнобедренный");
        } else {
            System.out.println("Треугольник разносторонний");
        }

        System.out.println("\nЗадача 3. Необходимо вывести на консоль фразу\"Привет мир\"10 раз");
        for (int index = 0; index < 10; index = index + 1) {
            System.out.println("Привет мир!");
        }

        System.out.println("\nЗадача 4. Напечатать на консоль все четные числа от 30 до 50 включительно");
        //Вариант А
        for (int index = 30; index < 51; index = index + 2) {
            System.out.println(index);
        }

        //Вариант Б
        for (int index = 30; index < 51; index = index + 1) {
            if (index % 2 == 0) {
                System.out.println(index);
            }
        }
        System.out.println("\nЗадача 5. Сколько денег мы вынесем из банка, если у нас есть 10 мил и мы будем печатать" +
                " деньги еще 15 дней,таким образом,что сумма будет увелтчиваться на 13% ежедневно.");
        //++ инкримент
        //-- дикримент
        double cash = 10_000_000;
        int percentPerDay = 13;
        for (int day = 1; day <= 15; day++) {
            cash = cash + cash * percentPerDay / 100;
            System.out.printf("\nПромежуточная сумма: %.2f", cash);
        }
        System.out.printf("\nИтоговая сумма: %.2f", cash);
    }
}




