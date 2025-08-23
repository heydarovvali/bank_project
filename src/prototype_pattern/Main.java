package prototype_pattern;

public class Main {
    public static void main(String[] args) {
        Phone originalPhone  = new Phone("Samsung","Galaxy S24",999.99);
        Phone clonedPhone = (Phone) originalPhone.clone();


        System.out.println("Original phone:");
        originalPhone.showInfo();

        System.out.println("Cloned phone:");
        clonedPhone.showInfo();
    }
}
