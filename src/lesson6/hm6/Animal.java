package lesson6.hm6;

public class Animal {
    private final String name;
    private double height;
    private double weight;
    private final String color;
    private final int legsCount;
    private String favoriteFood;

    public Animal(String name, double height, double weight, String color, int legsCount, String favoriteFood) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = color;
        this.legsCount = legsCount;
        this.favoriteFood = favoriteFood;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getColor() {
        return color;
    }

    public int getLegsCount() {
        return legsCount;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }

    public void speakName() {
        System.out.println("Меня зовут: " + name);
    }

    public void speakHeight() {
        System.out.println("Мой рост: " + height + " см");
    }

    public void speakWeight() {
        System.out.println("Мой вес: " + weight + " кг");
    }

    public void speakColor() {
        System.out.println("Мой цвет: " + color);
    }

    public void speakLegsCount() {
        System.out.println("У меня " + legsCount + " лап(ы)");
    }

    public void speakFavoriteFood() {
        System.out.println("Моя любимая еда: " + favoriteFood);
    }

    public void speakAllInfo() {
        System.out.println(" Информация о животном ");
        speakName();
        speakHeight();
        speakWeight();
        speakColor();
        speakLegsCount();
        speakFavoriteFood();
        System.out.println();
    }

    // Переопределение equals для сравнения животных
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Animal animal = (Animal) obj;
        return Double.compare(animal.height, height) == 0 &&
                Double.compare(animal.weight, weight) == 0 &&
                legsCount == animal.legsCount &&
                name.equals(animal.name) &&
                color.equals(animal.color) &&
                favoriteFood.equals(animal.favoriteFood);
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + name.hashCode();
        result = 31 * result + Double.hashCode(height);
        result = 31 * result + Double.hashCode(weight);
        result = 31 * result + color.hashCode();
        result = 31 * result + legsCount;
        result = 31 * result + favoriteFood.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return String.format("Животное{имя='%s', рост=%.1f, вес=%.1f, цвет='%s', лапы=%d, любимаяЕда='%s'}",
                name, height, weight, color, legsCount, favoriteFood);
    }
}
