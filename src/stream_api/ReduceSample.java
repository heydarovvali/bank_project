package stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReduceSample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("Cem: " + sum);
    }
}
