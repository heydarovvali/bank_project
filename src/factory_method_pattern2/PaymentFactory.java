package factory_method_pattern2;

public abstract class PaymentFactory {
    public abstract Payment createPayment();  // meqsed:Payment tipində bir obyekt yaratmaqdır, amma hansı növ Payment — bunu alt sinif qərar verir.



    //Bu metod bir ödəniş prosesini həyata keçirir.
    //Ancaq hansı növ ödəniş olduğunu bilmir – onu createPayment() təyin edir.
    public void processPayment(double amount) {
        Payment payment = createPayment();
        payment.pay(amount);
    }
}
