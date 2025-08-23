package data_structure_example;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class TreeMapAdvancedExample {
    public static void main(String[] args) {
        TreeMap<String, Integer> studentScore = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Şagird adını və balını daxil edin (dayandırmaq üçün 'bitir'):");

        while (true) {
            System.out.println("Ad: ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("bitir")) break;

            System.out.println("Bal :");
            int score = sc.nextInt();
            sc.nextLine();

            studentScore.put(name, score);

        }
        System.out.println("Şagirdlər (əlifba sırası ilə):");
        for (Map.Entry<String, Integer> entry : studentScore.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        if (!studentScore.isEmpty()) {
            String firstName = studentScore.firstKey();
            String lastName = studentScore.lastKey();

            System.out.println("Əlifba sırası ilə birinci ad: " + firstName + " → " + studentScore.get(firstName));
            System.out.println("Əlifba sırası ilə sonuncu ad: " + lastName + " → " + studentScore.get(lastName));

            int minScore = Integer.MAX_VALUE;
            int maxScore = Integer.MIN_VALUE;
            String minName = "", maxName = "";

            for (Map.Entry<String, Integer> entry : studentScore.entrySet()) {
                if (entry.getValue() > maxScore) {
                    maxScore = entry.getValue();
                    maxName = entry.getKey();
                }
                if (entry.getValue() < minScore) {
                    minScore = entry.getValue();
                    minName = entry.getKey();
                }
            }
            System.out.println("Ən yüksək bal: " + maxName + " → " + maxScore);
            System.out.println("Ən aşağı bal: " + minName + " → " + minScore);
        }
    }
}