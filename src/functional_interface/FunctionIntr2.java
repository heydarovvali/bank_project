package functional_interface;

import java.util.function.Function;

public class FunctionIntr2 {
    public static void main(String[] args) {
        Function<String,Integer> stringToInteger = s -> Integer.parseInt(s);

        String numberStr = "123";
        Integer number = stringToInteger.apply(numberStr);

        System.out.println("String deyer: " + numberStr);
        System.out.println("Integer deyer: " + number);
    }
}
