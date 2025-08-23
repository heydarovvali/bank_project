package abstract_factory_pattern2;

public class GreenVegetableFactory extends VegetableFactory{
    @Override
    public Vegetable createOnion() {
        return new GreenOnion();
    }

    @Override
    public Vegetable createPapper() {
        return new GreenPepper();
    }
}
