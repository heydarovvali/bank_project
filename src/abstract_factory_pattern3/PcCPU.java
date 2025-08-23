package abstract_factory_pattern3;
//Konkret Məhsullar Yaradirig
public class PcCPU implements CPU {
    @Override
    public void process() {
        System.out.println("Processing on PC CPU");
    }
}
