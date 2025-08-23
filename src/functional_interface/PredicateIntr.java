package functional_interface;

import java.util.function.Predicate;

public class PredicateIntr {
    public static void main(String[] args) {
        Predicate<Integer> isPositive = number -> number > 0;

        System.out.println(isPositive.test(5));
        System.out.println(isPositive.test(-4));
    }
}
