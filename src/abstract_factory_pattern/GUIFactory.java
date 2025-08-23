package abstract_factory_pattern;

public interface GUIFactory {  //abstrakt fabrik  Bütün konkret fabriklər bu interface-i implement etməlidir.
    Button createButton();
    Checkbox createCheckbox();
}
