package inner_classes.inner_class;

public class Outer {
    private String message = "Hello from Outer class!";

    // Inner class
    class Inner {
        void display() {
            System.out.println(message);
        }
    }

    public static void main(String[] args) {
        Outer outer = new Outer(); // Xarici class-ın obyekti yaranmalidir.
        Outer.Inner inner = outer.new Inner(); // Inner class-ın obyekti
        inner.display();
    }
}
