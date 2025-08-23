package object_pool_pattern;

public class Main {
    public static void main(String[] args) {
        ConnectionPool pool = new ConnectionPool(2);

        Connection con1 = pool.getConnection();
        if (con1 != null) {
            con1.connect();
        }

        Connection con2 = pool.getConnection();
        if (con2 != null) {
            con2.connect();
        }
        Connection con3 = pool.getConnection();
        pool.releaseConnection(con1);

        Connection con4 = pool.getConnection();
        if (con4 != null) {
            con4.connect();
        }
    }
}
