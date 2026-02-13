package lesson11.hm11;

import lesson11.interfaces.Quacksable;

public class RubberDuck extends Duck implements Quacksable {
    public RubberDuck(String name, int age, String composition) {
        super("Резиновая утка", name, age, composition);
    }

    @Override
    public void swim() {
        System.out.println("Плаваю в основном в ванной");
    }

    @Override
    public void quacks() {
        System.out.println("Издаю звуки при нажатии");
    }
}
