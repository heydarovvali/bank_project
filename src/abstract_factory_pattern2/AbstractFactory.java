package abstract_factory_pattern2;

public class AbstractFactory {
    public static void main(String[] args) {
        VegetabeFactoryManager manager = new VegetabeFactoryManager(new GreenVegetableFactory());
        GreenOnion greenOnion = (GreenOnion) manager.createOnion();
        System.out.println(greenOnion.getName());

        GreenPepper greenPepper = (GreenPepper) manager.createPapper();
        System.out.println(greenPepper.getName());

        manager = new VegetabeFactoryManager(new RedVegetableFactory());
        RedOnion redOnion = (RedOnion) manager.createOnion();
        System.out.println(redOnion.getName());

        RedPapper redPapper = (RedPapper) manager.createPapper();
        System.out.println(redPapper.getName());
    }
}
