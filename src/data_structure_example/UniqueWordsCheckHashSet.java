package data_structure_example;

import java.util.HashSet;
import java.util.Scanner;

public class UniqueWordsCheckHashSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> words = new HashSet<>();

        System.out.println("Cümlə daxil edin:");
        String sentence  = sc.nextLine();

        String[] wordArray = sentence.toLowerCase().split("\\s+");

        boolean duplicateFound = false;

        for (String word : wordArray) {
            if (words.contains(word)) {
                duplicateFound = true;
                break;
            }
            words.add(word);
        }
        if (duplicateFound) {
            System.out.println("Təkrar söz tapıldı.");
        }else {
            System.out.println("Bütün sözlər unikal idi.");
        }
    }
}
