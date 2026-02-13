package lesson11.hm11;

import java.util.Objects;

abstract class Duck {
    private final String type;
    private String name;
    private int age;
    private String composition;

    public Duck(String type, String name, int age, String composition) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.composition = composition;
    }

    public abstract void swim();

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getComposition() {
        return composition;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Duck duck = (Duck) o;
        return age == duck.age && Objects.equals(type, duck.type) && Objects.equals(name, duck.name) && Objects.equals(composition, duck.composition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, name, age, composition);
    }

    @Override
    public String toString() {
        return String.format("Утка - %S, имя - %s, возраст - %s, состоит из - %s", type,name, age, composition);
    }
}
