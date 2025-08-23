package data_structure_example;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListAverageExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("5 eded daxil edin");
        for (int i = 0; i < 5; i++) {
            int num = sc.nextInt();
            numbers.add(num);   // ArrayList-ə əlavə edirik
        }
        int sum = 0;
        for (Integer num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.size();
        System.out.println("Ortalama: " + average);
    }
}
