package proxy_pattern_example2;

public class Main {
    public static void main(String[] args) {
        Service service = new ProxyService();
        service.request();
    }
}
