package abstract_factory_pattern3;
//Konkret Factory-lər Yaradirig
public class PcFactory implements ComputerFactory {
    @Override
    public CPU createCPU() {
        return new PcCPU();
    }

    @Override
    public RAM createRAM() {
        return new PcRAM();
    }
}
