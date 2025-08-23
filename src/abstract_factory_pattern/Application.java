package abstract_factory_pattern;

public class Application {   // GUIFactory-dən komponentləri alır paint() metodunda onların paint() metodlarını çağırır Yəni heç bilmir MacButton istifadə olunur, ya WindowsButton
    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }
    public void paint(){
        button.paint();
        checkbox.paint();
    }
}
