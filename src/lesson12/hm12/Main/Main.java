package lesson12.hm12.Main;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nЗадание 1. Определение типов данных. Для каждого из приведенных ниже выражений" +
                " определите, к какому типу данных оно относится (примитивному или ссылочному)");

        int x = 10;
        System.out.println("\nint x = 10 - примитивный тип");

        String str = "Hello";
        System.out.println("String str = \"Hello\" - ссылочный тип");

        boolean isTrue = true;
        System.out.println("boolean isTrue = true - примитивный тип");

        double d = 3.14;
        System.out.println("double d = 3.14 - примитивный тип");

        Integer i = 20;
        System.out.println("Integer i = new Integer(20) - ссылочный тип");

        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("ArrayList<Integer> list = new ArrayList<>() - ссылочный тип");

        char c = 'a';
        System.out.println("char c = 'a' - примитивный тип");

        float f = 2.718f;
        System.out.println("float f = 2.718f - примитивный тип");

        System.out.println("\nЗадание2. Преобразование типов. Напишите код, который выполняет следующие преобразования:" +
                " \n1.Преобразуйте целое число int в строку String." +
                " \n2.Преобразуйте строку String, содержащее числовое значение." +
                " \n3. Преобразуйте вещественное число double в целое число int c потерей дробной части." +
                " \n4*. Преобразуйте массив целых чисел int[] в список ArrayList<Integer> с использованием автоупаковки.");

        int number = 3;
        String numberOne = String.valueOf(number);
        System.out.println("\nПреобразование числа  int в строку String - " + numberOne);

        String numderString = "5";
        int numberInt = Integer.parseInt(numderString);
        System.out.println("Преобразование строки String в число int - " + numberInt);

        double numberDouble = 3.45;
        int intNumber = (int) numberDouble;
        System.out.println("Преобразование вещественного числа duoble в число  int с потерей дробной части -"
                + intNumber);

        int[] goodArray = {4, 5, 8, 7, 6};
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        for (int index : goodArray) {
            integerArrayList.add(index);
        }
        System.out.println("Преобразование массива целых чисел int[] в список ArrayList<>() с использованием " +
                "автоупаковки - " + integerArrayList);

        System.out.println("\nЗадание 3. Работа с классами-обертками. " +
                "Создайте программу, которая демонстрирует работу с классами - обертками. Программа должна выполнять" +
                " следующее:" +
                "\n1. Создать объект класса Integer с помощью конструктора и метода valueOf()." +
                "\n2. Использовать метод equals() для сравнения двух объектов Integer." +
                "\n3. Применить метод parseInt() для преобразования строки в целое число.");

        Integer newInteger = new Integer(5);
        System.out.println("\nСоздание объекта класса Integer с помощью конструктора - " + newInteger);

        Integer oldInteger = Integer.valueOf(4);
        System.out.println("Создание объекта класса Integer методом valueOf - " + oldInteger);

        System.out.println("Сравнение 2 объектов Integer используя метод equals(), когда они не равны - "
                + newInteger.equals(oldInteger));

        String wordString = "5";
        int wordInt = Integer.parseInt(wordString);
        System.out.println("Преобразование строки String в число int методом parseInt() - " + wordInt);
    }
}

