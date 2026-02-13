package lesson11.hm11;


import lesson11.interfaces.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        LiveDuck liveDuck = new LiveDuck("Кряква", 2, "мясо и кости");
        RubberDuck rubberDuck = new RubberDuck("Арсенчик", 3, "каучук");
        PlushDuck plushDuck = new PlushDuck("Федя", 1, "шерсть и синтепон");

        ArrayList<Duck> ducks = new ArrayList<>();
        ducks.add(liveDuck);
        ducks.add(rubberDuck);
        ducks.add(plushDuck);

        for (Duck duck : ducks) {
            duck.swim();

            if (duck instanceof Flyable) {
                Flyable flyable = (Flyable) duck;
                flyable.fly();
            }

            if (duck instanceof Quacksable) {
                Quacksable quacksable = (Quacksable) duck;
                quacksable.quacks();
            }

            if (duck instanceof Reproducesable) {
                Reproducesable reproducesable = (Reproducesable) duck;
                reproducesable.reproduces();
            }
            System.out.println();
        }
    }
}
//Живая, плюшевая, резиновая утки
//тип, имя, возраст, состав(composition)
//определим, кто ест? - живая утка
//определим, кто плавает? - все утки
//определим, кто летает ? - живая утка
//определим, кто крякает? - живая и резиновая утки
//определим, кто размножается? - живая утка

