package object_pool_pattern;

public class Connection {
    private static int counter = 0;
    private int id;

    public Connection() {
        this.id = ++counter;
        System.out.println("Connection created: " + id);
    }
    public void connect(){
        System.out.println("Using connection: " + id);
    }
}
