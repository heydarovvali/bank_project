package comparable_example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements Comparable<Student> {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student other) {
        return this.age - other.age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Aysel", 22));
        list.add(new Student("Murad", 19));
        list.add(new Student("Elvin", 25));

        Collections.sort(list);
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
