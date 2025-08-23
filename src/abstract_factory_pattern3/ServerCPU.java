package abstract_factory_pattern3;

public class ServerCPU implements CPU {
    @Override
    public void process() {
        System.out.println("Processing on Server CPU");
    }
}
