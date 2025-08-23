package stream_api;

import java.util.Arrays;
import java.util.List;

public class SortedSample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Elvin", "Aysel", "Murad", "Zəhra");
        names.stream()
                .sorted()
                .forEach(System.out::println);
    }
}
