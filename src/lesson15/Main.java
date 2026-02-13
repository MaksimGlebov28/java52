package lesson15;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем пустой сет и наполняем его элементами");
        Set<Integer> set = new TreeSet<>();

        System.out.println("add(E e): Добавляет элемент в множество, если он отсутствует.");
        set.add(4);
        set.add(1);
        set.add(8);
        set.add(2);
        set.add(99);
        set.add(2);

        System.out.println(set + "\n");

        System.out.println("size(): Возвращает количество элементов в множестве.");
        System.out.println(set.size() + "\n");

        System.out.println("remove(Object o): Удаляет элемент из множества, если элемент присутствует.");
        set.remove(8);
        set.remove(15);
        System.out.println("size(): Возвращает количество элементов в множестве.");
        System.out.println(set.size() + "\n");

        System.out.println("isEmpty(): Проверяет, пусто ли множество.");
        System.out.println(set.isEmpty() + "\n");

//        for (Integer number : set) {
//            if (number == 2) {
//                set.remove(number);
//            }
//        }

        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == 2) {
                iterator.remove();
            }
        }
    }
}
