package lesson4.hm4;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Создать массив 6 на 6 (сразу с числами)\n" +
                " 2) Перезаписать во все ячейки нули (0)\n" +
                " 3) Вывести диагональ снизу вверх слева направо\n" +
                " 4) Вывести в шахматном порядке ");
        System.out.println("\nСоздать массив 6 на 6 сразу с числами (сразу с числами)");
        int[][] array = new int[6][6];
        int index = 4;
        for (int verticalIndex = 0; verticalIndex < array.length; verticalIndex++) {
            int nestedArray[] = array[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                nestedArray[horizontalIndex] = index++;
                System.out.print(nestedArray[horizontalIndex] + "\t");
            }
            System.out.println();

        }
        System.out.println("\nПерезаписать во все ячейки нули (0)");
        for (int verticalIndex = 0; verticalIndex < array.length; verticalIndex++) {
            int nestedArray[] = array[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                nestedArray[horizontalIndex] = 0;
                System.out.print(nestedArray[horizontalIndex] + " \t ");
            }
            System.out.println();
        }

        System.out.println("\nВывести диагональ снизу вверх слева направо");
        for (int verticalIndex = 0; verticalIndex < array.length; verticalIndex++) {
            int nestedArray[] = array[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                nestedArray[horizontalIndex] = 0;
                if (horizontalIndex + verticalIndex == nestedArray.length - 1) {
                    System.out.print(nestedArray[horizontalIndex] + " \t ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        System.out.println("\n Вывести в шахматном порядке");
        for (int verticalIndex = 0; verticalIndex < array.length; verticalIndex++) {
            int nestedArray[] = array[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                nestedArray[horizontalIndex] = 0;
                if ((horizontalIndex + verticalIndex) % 2 == 0) {
                    System.out.print(nestedArray[horizontalIndex] + " \t ");
                } else {
                    System.out.print(" \t ");
                }
            }
            System.out.println();
        }
    }
}

