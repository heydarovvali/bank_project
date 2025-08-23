package data_structure_example;

import java.util.HashMap;

public class HashMapAlgorimtExaple {  // tekrarlanan sorzerin sayini artirma
    public static void main(String[] args) {
        String sentence = "java is fun and java is powerful";

        String[] words = sentence.split(" ");

        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            if (wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        for (String key : wordCount.keySet()) {
            System.out.println(key + " -> " + wordCount.get(key));
        }
    }
}
