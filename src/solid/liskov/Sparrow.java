package solid.liskov;

public class Sparrow implements FlyingBird {   // Bu prinsipə görə, bir alt sinif (subclass) əsas sinifin (superclass) yerinə istifadə edilə bilməlidir və proqramın düzgün işləməsi təmin olunmalıdır.
    @Override
    public void fly() {
        System.out.println("Flying...");
    }

    @Override
    public void makeSound() {
        System.out.println("Chirp Chirp...");
    }
}

class Penguin implements Bird {    // İndi uçan və uçmayan quşları ayrıca interfeyslərlə ayırdıq və düzgün LSP prinsipi tətbiq etdik.

    @Override
    public void makeSound() {
        System.out.println("Honk Honk...");
    }
}
