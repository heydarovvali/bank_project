package abstract_factory_pattern3;

public class PcRAM implements RAM{
    @Override
    public void load() {
        System.out.println("Loading on PC RAM");
    }
}
