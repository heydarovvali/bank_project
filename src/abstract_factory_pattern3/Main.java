package abstract_factory_pattern3;

public class Main {
    public static void main(String[] args) {
        ComputerFactory pcFactory = new PcFactory();
        CPU pcCpu = pcFactory.createCPU();
        RAM pcRam = pcFactory.createRAM();

        pcCpu.process();
        pcRam.load();

        System.out.println("--------------------------");

        ComputerFactory serverFactory = new ServerFactory();
        CPU serverCpu = serverFactory.createCPU();
        RAM serverRam = serverFactory.createRAM();

        serverCpu.process();
        serverRam.load();
    }
}
