package hashmap_equals;

import java.util.Objects;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    public static void main(String[] args) {
        Person a = new Person("Ali", 25);
        Person b = new Person("Ali", 25);
        Person c = new Person("Ali", 25);
        Person d = null;
        //Reflexive
        System.out.println("Reflexive: " + a.equals(a));
        // Symmetric
        System.out.println("Symmetric (a equals b): " + a.equals(b));
        System.out.println("Symmetric (b equals a): " + b.equals(a));
        // Transitive
        System.out.println("Transitive (a equals b): " + a.equals(b));
        System.out.println("Transitive (b equals c): " + b.equals(c));
        System.out.println("Transitive (a equals c): " + a.equals(c));
        // Consistent
        System.out.println("Consistent (1): " + a.equals(b));
        System.out.println("Consistent (2): " + a.equals(b));
        // Null check
        System.out.println("Null check: " + a.equals(d));

    }
}
