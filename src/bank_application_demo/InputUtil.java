package bank_application_demo;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);
    public static String getString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
    public static int getInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine());
    }
    public static double getDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(sc.nextLine());
    }
}
