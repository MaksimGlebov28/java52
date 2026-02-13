package lesson14;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main1 {
    public static void main(String[] args) {
        List<Integer> numbersArrayList = new ArrayList<>();
        numbersArrayList.add(2);
        numbersArrayList.add(3);
        numbersArrayList.add(4);
        numbersArrayList.add(5);
        numbersArrayList.add(7);
        numbersArrayList.add(8);

        List<Integer> numbersLinkedList = new LinkedList<>();
        numbersLinkedList.add(2);
        numbersLinkedList.add(6);
        numbersLinkedList.add(5);
        numbersLinkedList.add(3);
        numbersLinkedList.add(3);
        numbersLinkedList.add(1);
        numbersLinkedList.add(8);

        System.out.println(numbersArrayList + "\n");
        System.out.println(numbersLinkedList + "\n");

        CollectionUtils collectionUtils = new CollectionUtilsImpl();
        System.out.println("Объединение двух коллекций с дубликатами:" + collectionUtils.union
                (numbersArrayList, numbersLinkedList));
        System.out.println("Пересечение двух коллекций с дубликатами:" + collectionUtils.intersection
                (numbersArrayList, numbersLinkedList));
        System.out.println("Разность двух коллекций:" + collectionUtils.difference(numbersArrayList, numbersLinkedList));
    }
}