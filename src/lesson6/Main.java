package lesson6;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Алина", 20, 3, "199-254-252 90");
        student1.toStudy();
        student1.truToMeet();
        Student student2 = new Student("Олег", 21, 4, "258-588-115 31");
        Student student3 = new Student("Алина", 20, 3, "199-254-252 90");
        student2.toStudy();
        student2.truToMeet();
        //  student1.setAge(21);
        // student1.setCourse(4);
        Student.testMethodOfStatic();
        System.out.println("Студент по имени " + student1.getName() + " поступил(а) в институт");
        System.out.println(student1);
        Object o = new Object();
        System.out.println(student1.equals(student3));

    }
}
