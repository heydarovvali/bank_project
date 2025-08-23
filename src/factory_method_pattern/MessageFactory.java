package factory_method_pattern;

public class MessageFactory {
    public static Message createMessage(String type) {
        if (type.equalsIgnoreCase("email")) {
            return new EmailMessage();
        } else if (type.equalsIgnoreCase("sms")) {
            return new SmsMessage();
        } else {
            throw new IllegalArgumentException("Düzgün mesaj növü deyil: " + type);
        }
    }
}

