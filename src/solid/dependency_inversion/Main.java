package solid.dependency_inversion;

public class Main {
    public static void main(String[] args) {  // Bu prinsipin əsas məqsədi yüksək səviyyəli (high-level) və aşağı səviyyəli (low-level) modulların asılılıqlarını invert etmək, yəni aşağı səviyyəli modulların yüksək səviyyəli modullardan asılı olmasının qarşısını almaqdır.
        Database mysqlDatabase = new MySQLDatabase();
        DataManager dataManagerWithMySQL = new DataManager(mysqlDatabase);
        dataManagerWithMySQL.loadData();


        Database postgresDatabase = new PostgreSQLDatabase();
        DataManager dataManagerWithPostgreSQL = new DataManager(postgresDatabase);
        dataManagerWithPostgreSQL.loadData();  //
    }
}
