package solid.interface_segregation;

public class Robot implements Workable {  // Bu prinsipə görə böyük interfeysləri kiçik interfeyslərə bölmək lazımdır ki, siniflər ehtiyac duymadıqları metodları implement etməyə məcbur olmasınlar.
    @Override
    public void work() {
        System.out.println("Robot is working...");
    }
}
