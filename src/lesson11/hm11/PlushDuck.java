package lesson11.hm11;

public class PlushDuck extends Duck {
    public PlushDuck(String name, int age, String composition) {
        super("Плюшевая утка", name, age, composition);
    }

    @Override
    public void swim() {
        System.out.println("Плаваю в любой луже, куда бросят");
    }
}
