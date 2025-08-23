package proxy_pattern_example4;

public class Vehicle implements IVehcile{
    @Override
    public void drive(Person person) {
        System.out.println(person.getName() + " " +person.getSurname() + " mashini idare edir...");
    }
}
