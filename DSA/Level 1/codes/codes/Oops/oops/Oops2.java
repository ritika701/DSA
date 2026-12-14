import java.util.*;

public class Oops2 {

    private static class Person {
        int age;
        String name;

        void sayHi(){
            System.out.println(name + " [" + age + "] says hello.");
        }
    }

    public static void swap1(Person p1, Person p2) {
        Person temp = p1;
        p1 = p2;
        p2 = temp;

        // p1.sayHi();
        // p2.sayHi();
    }

    public static void swap2(Person p1, Person p2) {
        int tage = p1.age;
        p1.age = p2.age;
        p2.age = tage;

        String tname = p1.name;
        p1.name = p2.name;
        p2.name = tname;

        p1.sayHi();
        p2.sayHi();
    }

    public static void swap3(Person p1, Person p2) {
        p1 = new Person();
        int tage = p1.age;
        p1.age = p2.age;
        p2.age = tage;

        p2 = new Person();
        String tname = p1.name;
        p1.name = p2.name;
        p2.name = tname;

        p1.sayHi();
        p2.sayHi();
    }

      public static void swap4(Person p1, Person p2) {
        int tage = p1.age;
        p1.age = p2.age;
        p2.age = tage;

        p2 = new Person();
        String tname = p1.name;
        p1.name = p2.name;
        p2.name = tname;

        p1 = new Person();

        p1.sayHi();
        p2.sayHi();
    }
    
    public static void main(String[] args) {
        //Case 1
        // Person p1 = new Person();
        // p1.age = 10;
        // p1.name = "A";

        // Person p2 = new Person();
        // p2.age = 20;
        // p2.name = "B";

        // p1.sayHi();
        // p2.sayHi();

        // Person p3 = p2;
        // p3.age = 30;
        // p3.name = "C";

        // p1.sayHi();
        // p2.sayHi();
        // p3.sayHi();

        // Case 2
        // Person p1 = new Person();
        // p1.age = 10;
        // p1.name = "A";

        // Person p2 = new Person();
        // p2.age = 20;
        // p2.name = "B";

        // p1.sayHi();
        // p2.sayHi();
        // swap1(p1, p2);
        // p1.sayHi();
        // p2.sayHi();

        // Case 3
        // Person p1 = new Person();
        // p1.age = 10;
        // p1.name = "A";

        // Person p2 = new Person();
        // p2.age = 20;
        // p2.name = "B";

        // p1.sayHi();
        // p2.sayHi();

        // swap2(p1, p2);

        // p1.sayHi();
        // p2.sayHi();

        //Case 4
        // Person p1 = new Person();
        // p1.age = 10;
        // p1.name = "A";

        // Person p2 = new Person();
        // p2.age = 20;
        // p2.name = "B";

        // p1.sayHi();
        // p2.sayHi();

        // swap3(p1, p2);

        // p1.sayHi();
        // p2.sayHi();

        //Case 5
        // Person p1 = new Person();
        // p1.age = 10;
        // p1.name = "A";

        // Person p2 = new Person();
        // p2.age = 20;
        // p2.name = "B";

        // p1.sayHi();
        // p2.sayHi();

        // swap4(p1, p2);

        // p1.sayHi();
        // p2.sayHi();
    }
}