package stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ForEachSample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Elvin", "Aysel", "Murad", "Zəhra");
        names.stream()
                .forEach(name -> System.out.println("Salam, " + name + "!"));
    }
}
