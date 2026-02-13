package lesson11.hm11;

import lesson11.interfaces.Eatable;
import lesson11.interfaces.Quacksable;
import lesson11.interfaces.Flyable;
import lesson11.interfaces.Reproducesable;

public class LiveDuck extends Duck implements Flyable, Eatable, Quacksable, Reproducesable {

    public LiveDuck(String name, int age, String composition) {
        super("Живая утка", name, age, composition);
    }

    @Override
    public void swim() {
        System.out.println("Плаваю, где хочу");
    }

    @Override
    public void eat() {
        System.out.println("Ем, что увижу на полу");
    }

    @Override
    public void quacks() {
        System.out.println("Издаю крякающие звуки");
    }

    @Override
    public void fly() {
        System.out.println("Больше люблю летать, чем ходить");
    }

    @Override
    public void reproduces() {
        System.out.println("Размножаюсь только по любви");
    }
}
