package inner_classes.local_inner_class;

public class Outer {
    void outerMethod() {
        class LocalInner{
            void display() {
                System.out.println("Hello from Local Inner class!");
            }
        }
        LocalInner localInner = new LocalInner();
        localInner.display();
    }

    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.outerMethod();
    }
}
