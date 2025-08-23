package factory_method_pattern;

public class EmailMessage implements Message {
    @Override
    public void send() {
        System.out.println("Email göndərildi.");
    }
}
