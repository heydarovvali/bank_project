package comparator_example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Student{
    private String name;
    private int age;

    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ali", 20));
        students.add(new Student("Zahra", 18));
        students.add(new Student("Murad", 22));

        // Yaşa görə sıralama (artan sıra)
        students.sort(new Comparator<Student>(){
            @Override
            public int compare(Student s1, Student s2) {
                return s1.getAge() - s2.getAge();
            }
        });
        System.out.println("Yaşa görə sıralama:");
        for(Student s : students){
            System.out.println(s);
        }

        // Ada görə sıralama (A-dan Z-yə)
        students.sort(new Comparator<Student>(){
            @Override
            public int compare(Student s1, Student s2) {
                return s1.getName().compareTo(s2.getName());
            }
        });
        System.out.println("Ada görə sıralama:");
        for(Student s : students){
            System.out.println(s);
        }
    }
}
