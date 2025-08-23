package proxy_pattern_example2;

public class RealService implements Service {
    @Override
    public void request() {
        System.out.println("Əsl servisin metodu çağırıldı.");
    }
}
