package proxy_pattern_example4;

public class Proxy {
    public static void main(String[] args) {
        Person vali = new Person();
        vali.setName("Vali");
        vali.setSurname("Heydarov");
        vali.setHasDriverLicense(true);

        Person ramal = new Person();
        ramal.setName("Ramal");
        ramal.setSurname("Quliyev");
        ramal.setHasDriverLicense(false);


        VehicleProxy vehicle = new VehicleProxy();
        vehicle.drive(ramal);
    }
}
