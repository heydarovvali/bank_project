package lamda_expression;

public class LambdaFunctionalInterface {
    public static void main(String[] args) {
        MathOperation sum = (a, b) -> a + b;
        MathOperation mltiply = (a, b) -> a * b;

        System.out.println("Toplama: " + sum.operate(5,3));
        System.out.println("Vurma: " + mltiply.operate(5,3));
    }
}
