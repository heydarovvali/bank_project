package object_pool_pattern;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
//Bu sinif Connection-ları idarə edir (verir və geri alır).
public class ConnectionPool {
    //availableConnections = hazır Connection-ların siyahısıdır.
    private List<Connection> availableConnections = new LinkedList<>();
    //maxSize dəyişəni — ən çox neçə Connection-umuz ola bilər, onu saxlayır.
    private int maxSize;

    public ConnectionPool(int size) {
        this.maxSize = size;


        //for dövrü ilə size sayda yeni Connection obyektləri yaradıb siyahıya əlavə edirik.
        //Yəni Connection-lar hazır saxlanır.
        //(Yenidən yaratmağa ehtiyac yoxdur!)
        for (int i = 0; i < size; i++) {
            availableConnections.add(new Connection());
        }
    }


    //getConnection() metodu: Connection istəyənlərə verir.
    public synchronized Connection getConnection() {
        if(availableConnections.isEmpty()) {
            System.out.println("No available connections. Please wait...");
            return null;
        }

        //Əgər Connection varsa:
        //Siyahıdan ilk Connection-u çıxarırıq (remove(0)).
        //İstifadə edilməsi üçün qaytarırıq.
        return availableConnections.remove(0);
    }

    //releaseConnection() metodu:
    //İşi bitmiş Connection-u geri siyahıya əlavə edir.
    public synchronized void releaseConnection(Connection connection) {
        availableConnections.add(connection);
        System.out.println("Connection released: " + connection);
    }
}
