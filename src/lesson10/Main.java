package lesson10;

class Main {
    public static void main(String[] args) {
        new Blackjack().start(5);
        Deck fullDeck = new Deck();
        fullDeck.getRandomCard();
    }
}
