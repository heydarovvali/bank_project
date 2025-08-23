package data_structure_example;

import java.util.Scanner;

public class HackerRankExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Ad və nömrə sayını soruşuruq
        System.out.print("Neçə nəfərin ad və nömrəsini daxil edəcəksən? ");
        int n = in.nextInt();
        in.nextLine();  // nextInt() sonrası ENTER-i uduruq

        // Nəfər sayı qədər dövr
        for (int i = 0; i < n; i++) {
            // Adı və nömrəni oxuyuruq
            System.out.print("Ad: ");
            String name = in.nextLine();  // Adı oxuyuruq

            System.out.print("Nömrə: ");
            int phone = in.nextInt();  // Nömrəni oxuyuruq
            in.nextLine();  // nömrədən sonra gələn ENTER-i uduruq

            System.out.println(name + " -> " + phone);  // Yadda saxlanmış məlumatı göstəririk
        }

        // Adları oxumağa başlayırıq
        System.out.println("\nİndi istədiyin qədər ad yaz, biz sadəcə sətrini göstərəcəyik:");

        while (in.hasNextLine()) {
            String line = in.nextLine();  // Tam sətiri oxuyuruq
            System.out.println("Oxunan sətir: [" + line + "]");
        }

        System.out.println("Proqram bitdi.");
    }
}