package factory_method_pattern;

public class SmsMessage implements Message {
    @Override
    public void send() {
        System.out.println("SMS göndərildi.");
    }
}
