package inner_nested_class_example;

public class OuterClass {
    // Inner class (non-static)
    class InnerClass {
        void display() {
            System.out.println("Bu Inner Class-dır");
        }
    }

    // Static nested class
    static class StaticNestedClass {
        void show(){
            System.out.println("Bu Static Nested Class-dır");
        }
    }
}
