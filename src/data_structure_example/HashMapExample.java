package data_structure_example;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put("apple",5);
        map.put("banana",10);
        map.put("orange",8);

        System.out.println(map.get("apple"));  //acarla deyeri elde edirik

        System.out.println(map); // butun acar-deyer cutlerini cap edirik

    }
}
