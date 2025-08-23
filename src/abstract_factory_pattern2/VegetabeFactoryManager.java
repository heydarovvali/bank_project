package abstract_factory_pattern2;

public class VegetabeFactoryManager {
    private VegetableFactory factory;

    public VegetabeFactoryManager(VegetableFactory factory) {
        this.factory = factory;
    }
    public Vegetable createOnion(){
        return factory.createOnion();
    }

    public Vegetable createPapper(){
        return factory.createPapper();
    }
}
