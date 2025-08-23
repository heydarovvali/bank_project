package functional_interface;

import java.time.LocalDate;
import java.util.function.Supplier;

public class SupplierIntr {
    public static void main(String[] args) {
        Supplier<LocalDate> currentDateSupplier = () -> LocalDate.now();

        LocalDate today = currentDateSupplier.get();

        System.out.println("Bugunki tarix: " + today);
    }
}
