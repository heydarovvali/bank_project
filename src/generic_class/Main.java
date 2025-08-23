package generic_class;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Dog> dogList = new ArrayList<>();
        dogList.add(new Dog());
        List<? extends Animal> animals = dogList;
        speak(animals);
    }


    public static void speak(List<? extends Animal> list) {
        for (Animal animal : list) {
            animal.makeSound();
        }
    }
}
