package solid.single_responsibility;
// Yalnız email göndərir
public class EmailSender {
    public void sendEmail(String content) {
        System.out.println("Sending report by email: " + content);
    }
}
