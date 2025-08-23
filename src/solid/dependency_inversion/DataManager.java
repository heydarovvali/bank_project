package solid.dependency_inversion;

public class DataManager {
    private Database database;

    public DataManager(Database database) {
        this.database = database;
    }

    public void loadData() {
        database.connect();
        System.out.println("Data loaded.");
    }
}
