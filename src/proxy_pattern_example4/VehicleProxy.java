package proxy_pattern_example4;

public class VehicleProxy implements IVehcile{  //Bu sinif bir proxy-dir. Yəni Vehicle obyektinə nəzarət edilmiş çıxış təqdim edir.
    private final Vehicle vehicle = new Vehicle();

    @Override
    public void drive(Person person) {
        if (!person.isHasDriverLicense()){
            System.out.println("Bu kisi mashin idare ede bilmez!!");
            return;
        }

        vehicle.drive(person);
    }
}
