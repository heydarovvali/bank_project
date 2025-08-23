package abstract_factory_pattern;

public class MacCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Painting Mac Checkbox");
    }
}
