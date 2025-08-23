package data_structure_example;

import java.util.TreeSet;

public class TreeSetExample {  // sadece unikal elementler olur
    public static void main(String[] args) {
        TreeSet set = new TreeSet();

        set.add(10);
        set.add(15);
        set.add(15);
        set.add(3);

        System.out.println(set);

    }
}
