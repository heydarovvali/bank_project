package inner_classes.anonymous_inner_class;

abstract class Animal {
    abstract void makeSound();

}
public class Main{
    public static void main(String[] args) {
        Animal cat = new Animal() {

            @Override
            void makeSound() {
                System.out.println("Meow! Meow!");
            }
        };
        cat.makeSound();
    }
}
