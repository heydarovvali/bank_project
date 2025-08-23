package data_structure_example;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapExampleReverse {
    public static void main(String[] args) {
        TreeMap<String,Integer> map = new TreeMap<>(Comparator.reverseOrder());

        map.put("Banana", 2);
        map.put("Apple", 1);
        map.put("Orange",3);

        System.out.println("Tərsinə sıralanmış TreeMap: " + map);
    }
}
