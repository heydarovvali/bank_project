package prototype_pattern2;

public class Main {
    public static void main(String[] args) {
        Warrior originalWarrior = new Warrior("Arslan");
        Warrior clonedWarrior = (Warrior) originalWarrior.clone();
        clonedWarrior.setName("Bahadır");

        originalWarrior.attack();
        clonedWarrior.attack();
    }
}
