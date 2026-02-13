package lesson10;

import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack {
    private Deck deck = new Deck();
    private Dealer dealer = new Dealer();
    private ArrayList<Player> players = new ArrayList<>();

    public void start(int playersQuantity) {
        if (playersQuantity < 1) {
            System.out.println("Нельзя создать игру на " + playersQuantity + " игроков. Укажите количество больше 0.");
            return;
        }

        if (playersQuantity > 5) {
            System.out.println("Нельзя создать игру на " + playersQuantity + " игроков. Укажите количество менее 6.");
            return;
        }

        System.out.println("Приветствуем тебя в игре блек джек");

        setupPlayers(playersQuantity);
        dealTwoСards();
        dealAdditionalCards();
        printResults();
        calculateWinMaxPoints();
        checkTheDealersNotWin();

    }

    //1 - создание игроков
    protected void setupPlayers(int playersQuantity) {
        Scanner scanner = new Scanner(System.in);
        players.add(dealer);
        for (int playerNumber = 1; playerNumber <= playersQuantity; playerNumber++) {
            System.out.println("Игрок " + playerNumber + ", введите свое имя:");
            String name = scanner.nextLine();
            Player player = new Player(name);
            players.add(player);
        }
    }

    //2 - раздать всем по 2 карты
    protected void dealTwoСards() {
        for (Player player : players) {
            Card card1 = deck.getRandomCard();
            Card card2 = deck.getRandomCard();

            player.addCard(card1);
            player.addCard(card2);
        }
    }

    //3 - раздать все остальные карты
    protected void dealAdditionalCards() {
        for (Player player : players) {
            while (player.doYouNeedMoreCards()) {
                Card card = deck.getRandomCard();
                player.addCard(card);
            }
        }
    }

    //4 - напечатать у кого сколько очков
    protected void printResults() {
        for (Player player : players) {
            System.out.printf("Игрок %s набрал %d очков\n", player.getName(), player.getPoints());
        }
    }

    //5 - определить и объявить победителя
    //Сначала определим, какой победный максимум (в пределах 21)
    protected int calculateWinMaxPoints() {
        int maxPoints = 0;
        for (Player player : players) {
            int playerPoints = player.getPoints();
            if (playerPoints > maxPoints && playerPoints <= 21) {
                maxPoints = player.getPoints();
            }
        }
        return maxPoints;
    }

    //Проверяем, что дилер не набрал максимум очков.
    private void checkTheDealersNotWin() {
        int maxPoints = calculateWinMaxPoints();
        if (dealer.getPoints() == maxPoints) {
            System.out.println("Дилер выйграл");
            return;
        }
        announceWinners();
    }

    //Выводим всех игроков, которые набрали победный максимум (победителей может быть несколько)
    private void announceWinners() {
        int maxPoints = calculateWinMaxPoints();
        for (Player player : players) {
            if (player.getPoints() == maxPoints) {
                System.out.printf("Игрок с именем %s победил\n", player.getName());
            }
        }
    }
}
