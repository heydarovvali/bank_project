package abstract_factory_pattern;

public class Main {
    public static void main(String[] args) {
        GUIFactory factory;

        String os = "Mac";

        if (os.equalsIgnoreCase("Windows")) {
            factory = new WindowsFactory();
        }else{
            factory = new MacFactory();
        }

        Application app = new Application(factory);
        app.paint();
    }
}
