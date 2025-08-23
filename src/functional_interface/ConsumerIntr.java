package functional_interface;

import java.util.function.Consumer;

public class ConsumerIntr {
    public static void main(String[] args) {
        Consumer<String> consumer = s->System.out.println(s);
        consumer.accept("Hello");
    }
}
