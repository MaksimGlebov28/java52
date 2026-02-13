package lesson14;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем новый список:");
        List<Integer> numbersArrayList = new ArrayList<>();
        numbersArrayList.add(1);
        numbersArrayList.add(3);
        numbersArrayList.add(3);
        numbersArrayList.add(5);
        numbersArrayList.add(8);
        numbersArrayList.add(2);

        List<Integer> numbersLinkedList = new LinkedList<>();
        numbersLinkedList.add(2);
        numbersLinkedList.add(6);
        numbersLinkedList.add(5);
        numbersLinkedList.add(3);
        numbersLinkedList.add(3);
        numbersLinkedList.add(1);
        numbersLinkedList.add(7);

        System.out.println(numbersArrayList + "\n");
        System.out.println(numbersLinkedList + "\n");

//        System.out.println("add(int index, E element): Добавляет элемент в список на определенной позиции.");
//        numbersArrayList.add(2,15);
//        System.out.println(numbersArrayList + "\n");
//
//        System.out.println("remove(int index): Удаляет элемент на определенной позиции.");
//        numbersArrayList.remove(3);
//        System.out.println(numbersArrayList + "\n");
//
//        System.out.println("set(int index, E element): Заменяет элемент на указанной позиции новым значением.");
//        numbersArrayList.set(0, 99);
//        System.out.println(numbersArrayList + "\n");
//
//        System.out.println("get(int index): Возвращает элемент на данной позиции.");
//        System.out.println(numbersArrayList.get(0) + "\n");
//
//        System.out.println("indexOf(Object o): Находит индекс первого вхождения данного объекта в списке.");
//        System.out.println(numbersArrayList.indexOf(99) + "\n");
//
//        System.out.println("lastIndexOf(Object o): Находит последний индекс вхождения данного объекта в списке.");
//        System.out.println(numbersArrayList.lastIndexOf(99) + "\n");
//
//        System.out.println("contains(Object o): Проверяет, содержит ли список данный объект.");
//        System.out.println(numbersArrayList.contains(99) + "\n");
//
////        System.out.println("clear(): Очищает список, удаляя все его элементы.");
////        numbersArrayList.clear();
////        System.out.println(numbersArrayList + "\n");
//
//        System.out.println("contains(Object o): Проверяет, содержит ли список данный объект.");
//        System.out.println(numbersArrayList.contains(99) + "\n");

        CollectionUtils collectionUtils = new CollectionUtilsImpl();
        System.out.println(collectionUtils.union(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.intersection(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.difference(numbersArrayList, numbersLinkedList));
    }
}
