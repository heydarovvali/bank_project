package functional_interface;

import java.util.function.Function;

public class FunctionIntr {
    public static void main(String[] args) {
        Function<String, Integer> getLength = str -> str.length();

        System.out.println(getLength.apply("Hello"));
        System.out.println(getLength.apply("Java"));
    }
}
