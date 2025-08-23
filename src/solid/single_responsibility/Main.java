package solid.single_responsibility;
// yeni qisaca her bir klass bir is gorur
public class Main {
    public static void main(String[] args) {
        ReportGenerator reportGenerator = new ReportGenerator();
        String report = reportGenerator.generateReport();

        FileSaver fileSaver = new FileSaver();
        fileSaver.saveToFile(report);

        EmailSender emailSender = new EmailSender();
        emailSender.sendEmail(report);
    }
}
