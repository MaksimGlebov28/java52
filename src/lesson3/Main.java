package lesson3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Вывести в консоль все числа от 0 до 10 кроме 2 и 5");
        for (int number = 0; number < 10; number++) {

            //Вариант 1
            //         if (number != 2 && number != 5) {
            //                System.out.println(number);
            // }

            //Вариант 2
            if (number == 2 || number == 5) {
                continue;
            }

            System.out.println(number);
        }

        System.out.println("Задача 2. Выводить все дни с начала года до 15 дня в месяце,прекратить на 5 дне 6 месяца");
//        for (int month = 1; month < 13; month++) {
//            for (int day = 1; day < 31; day++) {
//                if (day >= 15) {
//                    break;
//                }
//
//                if (month == 6 && day == 5) {
//                    return;
//                }
//
//                System.out.println("Месяц" + month + "день" + day);
//            }
//        }
//    }


        System.out.println("Пример работы с массивами");
        //1) Создание массива
        // сразу с числами
        long[] arraryForLongNumbers = {1, 6, 4, 87, 53, 3, 667};
        // считаем значения из каждой ячейки
        for (int index = 0; index <= arraryForLongNumbers.length - 1; index++) {
            // можно достать в переменную, чтобы затем поработать с этим значением
//            long number = arraryForLongNumbers[index];
            System.out.println(arraryForLongNumbers[index]);

        }
        // пустой
        double[] arrayForDoubleNumbers = new double[8];
        // запишем в пустой массив 3 числа 1.57, 2.76, 89.99
        arrayForDoubleNumbers[2] = 1.57;
        arrayForDoubleNumbers[0] = 2.76;
        arrayForDoubleNumbers[3] = 89.99;
        // считаем значения из каждой ячейки
        System.out.println("Вывод в консоль частичного пустого массива");
        for (int index = 0; index < arrayForDoubleNumbers.length; index++) {
            System.out.println(arrayForDoubleNumbers[index]);
        }

        System.out.println("Задача 3. Есть массив чисел, нужно вывести на консоль только четные числа, в обратном" +
                " порядке, все в одну строку,разделенные пробелом. Числа для массива {1, 4, 2, 5, 78, 8, 4 , 1 , 5, 6,98}");
        int[] intNumbers = {1, 4, 2, 5, 78, 8, 4, 1, 5, 6, 98};
        for (int index = intNumbers.length - 1; index >= 0; index--) {
            int number = intNumbers[index];
            if (number % 2 == 0) {
                System.out.printf(number + " ");
            }
        }
    }
}
