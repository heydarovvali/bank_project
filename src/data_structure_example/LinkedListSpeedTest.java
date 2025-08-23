package data_structure_example;

import java.util.ArrayList;
import java.util.List;

public class LinkedListSpeedTest {
    public static void main(String[] args) {
        int size = 100000;
        List<Integer> arraylist = new ArrayList<>();
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < size; i++) {
            arraylist.add(i);
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Arraylist elave etme vaxti: " + (endTime - startTime) + "ms");

        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            arraylist.remove(size/2);
        }
        endTime = System.currentTimeMillis();
        System.out.println("Arraylist ortadan silme vaxti: " + (endTime - startTime) + "ms");
    }
}
