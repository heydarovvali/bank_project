package factory_method_pattern2;

public class Main {
    public static void main(String[] args) {
        PaymentFactory factory = new PaypalPaymentFactory();
        factory.processPayment(100.0);

        PaymentFactory factory2 = new CreditCardPaymentFactory();
        factory2.processPayment(200.0);
    }
}
