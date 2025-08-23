package solid.liskov;

public class Main {
    public static void main(String[] args) {
        // Sparrow istifade edirik - FlyingBird olduğu üçün həm uçur, həm də səs çıxarır
        FlyingBird sparrow = new Sparrow();
        sparrow.fly();
        sparrow.makeSound();

        System.out.println("----------------");

        // Penguin istifade edirik - sadəcə səs çıxarır
        Bird penguin = new Penguin();
        penguin.makeSound();
    }
}
