package FunctionalInterface_example;

public class Main {
    public static void main(String[] args) {
        MyFunction func = () -> System.out.println("Metod isledi");
        func.execute();
    }
}
