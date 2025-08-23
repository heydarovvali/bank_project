package solid.interface_segregation;

public class Main {
    public static void main(String[] args) {
        Human human = new Human();
        Robot robot = new Robot();

        human.eat();
        human.work();

        robot.work();
    }
}
