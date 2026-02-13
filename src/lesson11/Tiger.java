package lesson11;

import lesson11.interfaces.Flyable;
import lesson11.interfaces.Huntable;

public class Tiger extends Animal implements Flyable, Huntable {
    public Tiger(String name, int age, String food) {
        super("Тигр", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Мясо");

    }

    @Override
    public void moveOnLegs() {
        System.out.println("Стелс на лапках");

    }

    @Override
    public void fly() {
        System.out.println("Охочусь из кустов на антилоп");

    }

    @Override
    public void hunt() {
        System.out.println("Громогласный рык");
    }
}
