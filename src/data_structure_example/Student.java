package data_structure_example;

import java.util.Comparator;
import java.util.TreeMap;

public class Student { // Comparator ile sinife gore siralamaq
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return name + "(" + age + ")";
    }
    public static void main(String[] args) {
        Comparator<Student> ageComparator = (s1, s2) -> Integer.compare(s1.age, s2.age);
        TreeMap<Student, String> map = new TreeMap<>(ageComparator);
        map.put(new Student("Ali", 20), "A");
        map.put(new Student("Elnur", 18), "B");
        map.put(new Student("Ayan", 22), "C");

        System.out.println("TreeMap (yaşa görə sıralı):");
        for (Student s : map.keySet()) {
            System.out.println(s + " -> " + map.get(s));
        }
    }
}

