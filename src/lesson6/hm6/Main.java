package lesson6.hm6;

public class Main {
    public static void main(String[] args) {
        System.out.println("СОЗДАНИЕ ЖИВОТНЫХ\n");

        Animal cat = new Animal("Матроскин", 25.5, 4.2, "черный", 4, "рыба");
        Animal catTwin = new Animal("Матроскин", 25.5, 4.2, "черный", 4, "рыба");
        Animal dog = new Animal("Шарик", 45.0, 12.5, "коричневый", 4, "кость");

        System.out.println("1.Вывод информации о всех животных:");
        cat.speakAllInfo();
        catTwin.speakAllInfo();
        dog.speakAllInfo();

        System.out.println("2.Животные сообщают о своих параметрах по отдельности:");
        System.out.print("Кот: ");
        cat.speakName();
        cat.speakFavoriteFood();

        System.out.print("\nСобака: ");
        dog.speakName();
        dog.speakWeight();

        System.out.println("\n3.Изменение параметров животных:");

        cat.setHeight(26.0);
        cat.setWeight(4.5);
        cat.setFavoriteFood("молоко");

        System.out.println("После изменений кот теперь имеет:");
        cat.speakHeight();
        cat.speakWeight();
        cat.speakFavoriteFood();

        System.out.println("\n4. Доступ к данным извне:");
        System.out.println("Имя кота: " + cat.getName());
        System.out.println("Цвет кота: " + cat.getColor());
        System.out.println("Количество лап у собаки: " + dog.getLegsCount());

        System.out.println("\n5.Сравнение животных:");

        System.out.println("Кот и его близнец равны? " + cat.equals(catTwin));
        System.out.println("После изменений кот и близнец равны? " + cat.equals(catTwin));
        catTwin.setHeight(26.0);
        catTwin.setWeight(4.5);
        catTwin.setFavoriteFood("молоко");
        System.out.println("После синхронизации изменений кот и близнец равны? " + cat.equals(catTwin));
        System.out.println("Кот и собака равны? " + cat.equals(dog));

        System.out.println("\n6.Проверка hashCode:");
        System.out.println("HashCode кота: " + cat.hashCode());
        System.out.println("HashCode близнеца: " + catTwin.hashCode());
        System.out.println("HashCode собаки: " + dog.hashCode());
        System.out.println("HashCode кота и близнеца совпадают? " + (cat.hashCode() == catTwin.hashCode()));

        System.out.println("\n7.Вывод через toString():");
        System.out.println(cat);
        System.out.println(catTwin);
        System.out.println(dog);

        System.out.println("\n8.Демонстрация неизменяемости некоторых параметров:");
        System.out.println("Имя кота всегда будет: " + cat.getName());
        System.out.println("Цвет кота всегда будет: " + cat.getColor());
        System.out.println("Количество лап у кота всегда будет: " + cat.getLegsCount());
    }
}
