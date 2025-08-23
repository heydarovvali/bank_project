package data_structure_example;

public class ArrayMaxExample {
    public static void main(String[] args) {
        int[] numbers = {12, 5, 8, 22, 9, 3};
        int max = numbers[0];  // ilkin olaraq birinci elementi götürürük
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];  // daha böyük ədəd tapıldıqda dəyişdiririk
            }
        }
        System.out.println("En boyuk eded: " + max);
    }
}
