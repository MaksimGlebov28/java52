package lesson7;

import java.util.Scanner;

public class CheapTripController {
    private CheapTripDB db = new CheapTripDB();

    public void start() {
        System.out.println("Добрый день! Я ваш персональный гид.");
        boolean isNeedContinue = true;
        while (isNeedContinue) {
            System.out.println("выберите фильтр, по которому вы хотите искать туры.");
            System.out.println("1 - поиск туров по стране.");
            System.out.println("2 - поиск туров по городу.");
            System.out.println("3 - поиск туров по цене.");
            System.out.println("4 - поиск по цене и звездам.");
            System.out.println("5 - просмотр всех возможных туров.");
            System.out.println("0 - выход из программы");


            Scanner scanner = new Scanner(System.in);
            int userChoice = scanner.nextInt();
            scanner.nextLine();

            if (userChoice == 1) {
                System.out.println("Введите страну, куда вы хотите поехать.");
                String country = scanner.nextLine();
                db.searchByCountry(country);
            } else if (userChoice == 2) {
                System.out.println("Введите город, куда вы хотите поехать.");
                String city = scanner.nextLine();
                db.searchByCity(city);
            } else if (userChoice == 3) {
                System.out.println("Введите стоимость от - до.");
                int from = scanner.nextInt();
                int to = scanner.nextInt();
                db.searchByPrice(from, to);
            } else if (userChoice == 4) {
                System.out.println("Ведите стоимость от - до и количество звезд");
                int from = scanner.nextInt();
                int to = scanner.nextInt();
                int numberStars = scanner.nextInt();
                db.searchByPriceAndStars(from, to, numberStars);
            } else if (userChoice == 5) {
                System.out.println("Список всех возможных туров");
                db.searchByAllTours();
            } else if (userChoice == 0) {
                isNeedContinue = false;
            } else {
                System.out.println("Такого тура в базе нет");
            }
            System.out.println("Спасибо за выбор нашей программы, ждем вас еще в следующий раз");
        }
    }
}
//Домашнее задание
// реализовать поиск по "городу", "Просмотр всех туров" и "Поиск по цене и по звездам одновременно"
