package Lesson17;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создадим мапу для хранения гейтов (выход на посадку) и соответствующих им рейсов");
        Map<Integer, String> gates = new HashMap<>();

        System.out.println("Добавим туда несколько записей");
        gates.put(7, "Стамбул - Париж");
        gates.put(4, "Стамбул - Москва");
        gates.put(2, "Стамбул - Кривой Рог");
        gates.put(5, "Стамбул - Санкт - Петербург");
        gates.put(1, "Стамбул - Токио");

        System.out.println("Передадим мапу в консоль и посмотрим вывод: " + gates);

        System.out.println();
        for (Integer key : gates.keySet()) {
            System.out.printf("Посадку на рейс \"%s\" осуществляется в гейте № %d\n", gates.get(key), key);
        }

        System.out.println();
        for (Map.Entry<Integer, String> entry : gates.entrySet()) {
            System.out.printf("Посадку на рейс \"%s\" осуществляется в гейте № %d\n", entry.getValue(), entry.getKey());
        }
        System.out.println("\nЗаменим рейс для выхода номер 5");
        gates.put(5, "Стамбул - Бишкек");

        System.out.println("\nПроверим, какой теперь рейс пишет в консоли для выхода номер 5");
        System.out.println(gates.get(5));

        System.out.println("\nПроверим, есть ли в этом аэропорте рейс Стамбул - Кривой Рог");
        if(gates.containsValue("Стамбул - Кривой Рог")) {
            System.out.println("Такой рейс есть");
        } else
            System.out.println("Такого рейса нет");

        System.out.println("\nПроверим, есть ли в этом аэропорте гейт 71");
        if(gates.containsKey(71)) {
            System.out.println("Такой гейт есть");
        } else
            System.out.println("Такого гейта нет");

        System.out.println("Проверим размер мапы до удаления гейта номер 4");
        System.out.println("Размер мапы:"+ gates.size());

        System.out.println("Удалим гейт номер 4");
        gates.remove(4);

        System.out.println("Проверим размер мапы после удаления гейта номер 4");
        System.out.println("Размер мапы:"+ gates.size());

        System.out.println("Очистим всю мапу");
        //gates.clear();

        System.out.println("Проверим размер мапы после очистки");
        System.out.println("Размер мапы:"+ gates.size());

        System.out.println("Проверим, пустая ли мапа с помощью тернарного оператора");
        System.out.println(gates.isEmpty() ? "да" : "нет");

    }
}
