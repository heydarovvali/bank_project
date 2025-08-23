package abstract_factory_pattern3;

public class ServerRAM implements RAM{
    @Override
    public void load() {
        System.out.println("Loading on Server RAM");
    }
}
