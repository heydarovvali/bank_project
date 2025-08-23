package abstract_factory_pattern2;

public class RedVegetableFactory extends VegetableFactory{
    @Override
    public Vegetable createOnion() {
        return new RedOnion();
    }

    @Override
    public Vegetable createPapper() {
        return new RedPapper();
    }
}
