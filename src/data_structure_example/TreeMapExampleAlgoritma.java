package data_structure_example;

import java.util.Scanner;
import java.util.TreeMap;

public class TreeMapExampleAlgoritma {
    public static void main(String[] args) {
        TreeMap<String, Integer> students = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Tələbə adı və balını daxil edin (bitirmək üçün 'bitir' yazın):");

        while (true) {
            System.out.print("Ad: ");
            String name = sc.next();
            if (name.equalsIgnoreCase("bitir")) break;

            System.out.print("Bal: ");
            int score = sc.nextInt();

            students.put(name, score); // TreeMap-də açar: ad, dəyər: bal
        }

        System.out.println("\nTələbələr (əlifba sırası ilə):");
        for (String name : students.keySet()) {
            System.out.println(name + " → " + students.get(name));
        }
    }
}
