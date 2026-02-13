package Lesson18.hm;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(-5, 0, 3, -2, 10, 7);
        List<String> words = Arrays.asList("java", "functional", "interface", "lambda");

        System.out.println("\nФункциональный интерфейс Predicate ");
        System.out.println("Исходный список чисел: " + numbers);
        // Использование Predicate через отдельный класс
        Predicate<Integer> positivePredicate = new PositiveNumberPredicate();
        System.out.print("Положительные числа:");
        for (Integer n : numbers) {
            if (positivePredicate.test(n)) {
                System.out.print(n + " ");
            }
        }
        System.out.println();

        // Использование Predicate через анонимную функцию (лямбда)
        Predicate<Integer> evenPredicate = n -> n % 2 == 0;
        System.out.print("Четные числа: ");
        for (Integer n : numbers) {
            if (evenPredicate.test(n)) {
                System.out.print(n + " ");
            }
        }
        System.out.println();


        System.out.println("\nФункциональный интерфейс Consumer ");
        System.out.println("Исходный список слов: " + words);
        // Использование Consumer через отдельный класс
        Consumer<String> uppercaseConsumer = new UppercaseConsumer();
        System.out.println("Слова в верхнем регистре:");
        words.forEach(uppercaseConsumer);

        // Использование Consumer через анонимную функцию (лямбда)
        Consumer<String> lengthConsumer = text ->
                System.out.println("Слово: \"" + text + "\", длина: " + text.length());
        System.out.println("\nДлины слов:");
        words.forEach(lengthConsumer);


        System.out.println("\nФункциональный интерфейс Function");
        // Использование Function через отдельный класс
        Function<Integer, Integer> squareFunction = new SquareFunction();
        System.out.println("Квадрат числа 5: " + squareFunction.apply(5));
        System.out.println("Квадрат числа 12: " + squareFunction.apply(12));

        // Использование Function через анонимную функцию
        Function<String, Integer> lengthFunction = String::length;
        System.out.println("Длина строки 'Hello': " + lengthFunction.apply("Hello"));

        // Пример с Function интерфейсом
        System.out.println("\nФункция преобразования числа в строку с префиксом:");
        java.util.function.Function<Integer, String> numberFormatter = n -> "Число: " + n;
        numbers.stream()
                .map(numberFormatter)
                .forEach(System.out::println);


        System.out.println("\nФункциональный интерфейс Supplier");
        // Использование Supplier через отдельный класс
        Supplier<String> timestampSupplier = new TimestampSupplier();
        System.out.println(timestampSupplier.get());

        // Использование Supplier через анонимную функцию
        Supplier<Double> piSupplier = () -> 3.14159;
        System.out.println("Значение PI: " + piSupplier.get());

        // Пример с Supplier интерфейсом
        System.out.println("\nГенерация случайных чисел:");
        java.util.function.Supplier<Double> randomSupplier = () -> Math.random() * 100;

        for (int i = 0; i < 3; i++) {
            System.out.printf("Случайное число: %.2f%n", randomSupplier.get());
        }

        //Использование UnaryOperator через отдельный класс
        System.out.println("\nФункциональный интерфейс UnaryOperator");
        UnaryOperator<Integer> squareOperator = new SquareOperator();
        System.out.println("Квадрат числа 5: " + squareOperator.apply(5));
        System.out.println("Квадрат числа 12: " + squareOperator.apply(12));

        // Использование UnaryOperator через анонимную функцию (лямбда)
        UnaryOperator<Integer> absoluteValueOperator = Math::abs;

        System.out.println("Абсолютное значение -10: " + absoluteValueOperator.apply(-10));
        System.out.println("Абсолютное значение 7: " + absoluteValueOperator.apply(7));

        System.out.print("\nКвадраты чисел: ");
        for (int num : numbers) {
            System.out.print(squareOperator.apply(num) + " ");
        }
    }
}



