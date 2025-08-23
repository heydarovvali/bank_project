package data_structure_example;

import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(5, "Five");
        treeMap.put(1, "One");
        treeMap.put(3, "Three");
        treeMap.put(2, "Two");

        System.out.println("TreeMap: " + treeMap);  //TreeMap acarlari siralayaraq saxlayir
    }
}
