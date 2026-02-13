package Lesson17;

import java.util.*;

public class Fridge {
    private final Map<String, Integer> products = new HashMap<>();
    private int count;

    //Положить продукт в холодильник
    public void addProduct(String product, int weight) {
        if (products.containsKey(product)) {
            int currentWeight = products.get(product);
            products.put(product, currentWeight + weight);
        } else {
            products.put(product, weight);
        }
    }

    //Взять продукт из холодильника
    public void takeProduct(String product, int weight) {
        if (!products.containsKey(product)) {
            System.out.println("Продукт " + product + " отсутствуют в холодильнике");
            return;
        }

        int currentQuantity = products.get(product);
        if (currentQuantity < weight) {
            System.out.println("Недостаточно продукта " + product + ". Доступно: " + currentQuantity);
            return;
        }

        int newQuantity = currentQuantity - weight;
        if (newQuantity == 0) {
            products.remove(product);
        } else {
            products.put(product, newQuantity);
        }

        System.out.println("Взято " + weight + " единиц продукта " + product + " ");
    }

    //Вывести вес всех продуктов в холодильнике(сумма)
    public int getTotalWeight() {
        int totalWeight = 0;
        for (int weight : products.values()) {
            totalWeight += weight;
        }
        return totalWeight;
    }

    public void printAllProducts() {
        System.out.println("\nПродукты в холодильнике:");
        for (Map.Entry<String, Integer> entry : products.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " г");
        }
    }

    public void printAllProductsFromZToA() {
        Set<String> productNames = new TreeSet<>(Comparator.reverseOrder());
        productNames.addAll(products.keySet());
        productNames.forEach(productName -> System.out.println(productName + " - " + products.get(productName)));

        //       То же самое
        //        for (String productName : productNames) {
        //            System.out.println(productName + " - " + products.get(productName));
       // }
    }

    //Метод для получения веса конкретного продукта
    public int getProductWeight(String product) {
        if (products.containsKey(product)) {
            return products.get(product);
        } else {
            System.out.println("\nПродукт \"" + product + "\" не найден в холодильнике");
            return 0;
        }
    }

    public String getFirstProductToFinish() {
        if (products.isEmpty()) {
            return "Холодильник пуст!";
        }

        Map.Entry<String, Integer> firstExpiring = Collections.min(
                products.entrySet(),
                Map.Entry.comparingByValue()
        );

        return firstExpiring.getKey();
    }

    //Вывести наименование продукта, которого больше всего
    public void getProductsWithMaxWeight(Fridge fridge) {
        if (products.isEmpty()) {
            return;
        }

        int maxWeight = Collections.max(products.values());

        List<String> maxProducts = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : products.entrySet()) {
            if (entry.getValue() == maxWeight) {
                maxProducts.add(entry.getKey());
            }
        }
        System.out.println("\nПродукты с наибольшим количеством (" + fridge.products.get(maxProducts.get(0)) +
                " грамм): " + maxProducts);
    }

    //Вывести все продукты (название + вес) по весу от большего к меньшему
    public void printProductsByWeightDesc() {
        List<Map.Entry<String, Integer>> sortedProducts = new ArrayList<>(products.entrySet());

        sortedProducts.sort(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        System.out.println("\nПродукты по весу (от большего к меньшему):");
        for (Map.Entry<String, Integer> entry : sortedProducts) {
            System.out.println(entry.getKey() + " - " + entry.getValue() + "г");
        }
    }
}


