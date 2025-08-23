package inner_classes.satatic_inner_class;

public class Outer {
    static class Inner {
        void display() {
            System.out.println("Hello from Static Inner class!");
        }
    }

    public static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner(); // klasin adi ile bir basha istifade edilir.
        inner.display();
    }
}
