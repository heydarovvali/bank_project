import java.util.stream.Stream;

public class Test1 {
    public static void main(String[] args) {
        Stream<Integer> integerStream = Stream.of(1, 2, 3);
        System.out.println(integerStream);
        integerStream
                .filter(i -> {
                    System.out.println(i);
                    return i < 3;
                })
                .forEach(i -> {
                });

    }
}
