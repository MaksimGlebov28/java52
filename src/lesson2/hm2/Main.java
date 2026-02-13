package lesson2.hm2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Вы хотите разместить вклад в банке на сумму 1 миллион 200 тысяч рублей" +
                "Срок вклада 1 год\n" +
                "Вам предложено 2 варианта\n" +
                "Вариант 1 - с ежемесячной капитализацией по ставке 22%\n" +
                "Вариант 2 - с начислением процентов в конце срока по ставке 22,5%\n" +
                "1) Определить, какая сумма у вас накопится к концу сроку вклада по обоим вариантам\n" +
                "2) Выбрать наиболее выгодный\n" +
                "3) Вывести результаты в консоль");
        double contribution = 1_200_000;
        double rateWithCapitalization = 22;
        double rateWithoutCapitalization = 22.5;
        int months = 12;

        // Вариант 1 - с ежемесячной капитализацией
        // double monthlyRate =  rateWithCapitalization / month;
        //double totalWithCapitalization = contribution * Math.pow(1 + monthlyRate, 12);
        // System.out.printf("\nВариант 1 (22%% с ежемесячной капитализацией): %.2f руб.%n", totalWithCapitalization);

        // Вариант 2 - проценты в конце срока
        // double totalWithoutCapitalization = contribution * (1 + rateYears);
        // System.out.printf("\nВариант 2 (22.5%% с начислением в конце срока): %.2f руб.%n", totalWithoutCapitalization);

        // System.out.printf("\nВыгоднее: Вариант %d%n", totalMonth > totalYears ? 1 : 2);

        // Cпособ расчета через цикл for:

        double monthlyRate = rateWithCapitalization / months;
        double totalWithCapitalization = contribution;
        for (int month = 1; month < months; month++) {
            totalWithCapitalization = totalWithCapitalization + totalWithCapitalization * monthlyRate / 100;
            System.out.printf("\nПромежуточная сумма : %.2f", totalWithCapitalization);
        }

        double totalWithoutCapitalization = contribution * (1 + rateWithoutCapitalization);

        System.out.printf("\nВариант 1 (22%% с ежемесячной капитализацией): %.2f руб.%n", totalWithCapitalization);
        System.out.printf("Вариант 2 (22.5%% с начислением в конце срока): %.2f руб.%n", totalWithoutCapitalization);

        if (rateWithCapitalization > rateWithoutCapitalization) {
            System.out.println("Вариант 1 выгоднее Варианта 2 ");
        } else if (rateWithCapitalization < rateWithoutCapitalization) {
            System.out.println("Вариант 2 выгоднее Варианта 1 ");
        } else if (rateWithCapitalization == rateWithoutCapitalization) {
            System.out.println("Вариант 1 равен Варианту 2 ");
        }
    }
}

