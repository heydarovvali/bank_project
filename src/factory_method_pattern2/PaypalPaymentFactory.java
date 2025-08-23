package factory_method_pattern2;

public class PaypalPaymentFactory extends PaymentFactory {
    public Payment createPayment() {
        return new PaypalPayment();
    }
}
