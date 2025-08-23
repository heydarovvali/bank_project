package proxy_pattern_example3;

public class Main {
    public static void main(String[] args) {
        BankService service1 = new ProxyBankService("Elvin123");
        service1.withdraw("123456789",500);

        BankService service2 = new ProxyBankService("Xeta");
        service2.withdraw("123456789",500);
    }
}
