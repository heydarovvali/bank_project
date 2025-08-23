package stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectSample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Elvin", "Aysel", "Murad", "Zəhra");
        List<String> upperNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upperNames);
    }
}
