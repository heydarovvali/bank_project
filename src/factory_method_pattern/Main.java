package factory_method_pattern;

public class Main {
    public static void main(String[] args) {
        Message email = MessageFactory.createMessage("email");
        email.send();

        Message sms = MessageFactory.createMessage("sms");
        sms.send();
    }
}
