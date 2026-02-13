package lesson6;

import java.util.Objects;

public class Student {
    private final String snils;
    private String name;
    private int age;
    private int course;

    public Student(String name, int age, int course, String snils) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.snils = snils;
    }

    public void toStudy() {
        System.out.println("Я учусь на " + course + " курсе.");
    }

    public void truToMeet() {
        System.out.println("Привет! Меня зовут " + name +" а тебя?");
    }

    public  static void testMethodOfStatic() {
        System.out.println("ДЕМОНСТРАЦИЯ СТАТИЧЕСКОГО МЕТОДА");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public int getCourse() {
        return course;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && course == student.course && Objects.equals(snils, student.snils) && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snils, name, age, course);
    }

    @Override
    public String toString() {
        return "Я студент курса номер " + course + ", меня зовут " + name + ", мне " + age + " лет, мой снилс:" + snils;
    }
}
