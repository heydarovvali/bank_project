package inner_nested_class_example;

public class InnerMain {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();  // Əsas class obyektini yarat
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
