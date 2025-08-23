package prototype_pattern2;

public class Warrior extends CharacterPrototype {

    public Warrior(String name) {
        super(name, "Warrior");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " swings a sword!");
    }
}
