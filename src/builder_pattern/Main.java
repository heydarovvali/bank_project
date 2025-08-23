package builder_pattern;

public class Main {
    public static void main(String[] args) {

        Car car1 = Car.builder()
                .engine("v8")
                .model("m5")
                .price(195000)
                .manufacturer("BMW")
                .type("sedan")
                .build();

        System.out.println(car1);
    }
}
