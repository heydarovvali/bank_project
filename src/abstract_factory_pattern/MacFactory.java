package abstract_factory_pattern;

public class MacFactory implements GUIFactory{  // Bu Mac üçün fabrikadır. GUIFactory interface-ni implement edir və Mac üçün uyğun komponentləri yaradır.
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
