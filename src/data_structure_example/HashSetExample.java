package data_structure_example;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Apple");
        set.add(null);
        set.add("Banana");
        set.add(null); // ikinci dəfə null əlavə etməyə çalışırıq - set.add(null); ikinci dəfə heç bir effekt vermir, çünki HashSet dublikat qəbul etmir.
        System.out.println(set);
        System.out.println(set.contains("Apple"));  //true
        System.out.println(set.remove("Banana")); //true
    }
}
