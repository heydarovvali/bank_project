package abstract_factory_pattern;

public class MacButton implements Button{
    @Override
    public void paint() {
        System.out.println("Painting Mac Button");
    }
}
