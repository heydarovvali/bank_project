package abstract_factory_pattern3;

public class ServerFactory implements ComputerFactory{
    @Override
    public CPU createCPU() {
        return new ServerCPU();
    }

    @Override
    public RAM createRAM() {
        return new ServerRAM();
    }
}
