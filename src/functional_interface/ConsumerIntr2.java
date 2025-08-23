package functional_interface;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerIntr2 {
    public static void main(String[] args) {
        List<String> names = List.of("Tony","Mike","Jerry");

        Consumer<String> printName = name -> System.out.println("Hello, " + name + "!");
        names.forEach(printName);
    }
}
