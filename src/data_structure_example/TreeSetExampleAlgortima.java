package data_structure_example;

import java.util.Scanner;
import java.util.TreeSet;

public class TreeSetExampleAlgortima {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Eded daxil edin (bitirmek ucun -1 yazin):");

        while (true){
            int num = sc.nextInt();
            if (num == -1) break;

            numbers.add(num);
        }
        System.out.println("Tekrarsiz artan sirada ededler:");
        for (Integer num : numbers){
            System.out.println(num);
        }
     }
}
