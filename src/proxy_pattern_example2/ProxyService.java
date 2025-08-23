package proxy_pattern_example2;

public class ProxyService implements Service{
    private RealService realService;

    @Override
    public void request() {
        System.out.println("Proxy: İcazə yoxlanılır...");

        if (realService == null) {
            realService = new RealService();
        }

        System.out.println("Proxy: Əsl servisi çağırır...");
        realService.request();
    }
}
