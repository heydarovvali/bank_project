package data_structure_example;

import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListOddReverse {
    public static void main(String[] args) {
        LinkedList<Integer> oddNumbers = new LinkedList();
        Scanner sc = new Scanner(System.in);
        System.out.println("Eded daxil edin (bitirmek ucun -1 yazin):");

        while (true) {
            int num = sc.nextInt();
            if (num == -1) break;

            if (num % 2 != 0){
                oddNumbers.addFirst(num);
            }
        }

        System.out.println("Tek ededler (eks sira ile):");
        for (int number : oddNumbers) {
            System.out.print(number + " ");
        }
    }
}
