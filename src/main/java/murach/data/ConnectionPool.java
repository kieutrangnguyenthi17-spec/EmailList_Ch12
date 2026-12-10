package murach.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionPool {

    private static ConnectionPool pool = null;

    private ConnectionPool() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }

    public Connection getConnection() {
        try {
            String url= "jdbc:postgresql://dpg-dccl0aff3r2c73fttas0-a.singapore-postgres.render.com:5432/murach_db_pxka?sslmode=require";
            String user = "murach_db_pxka_user";
            String pass = "a9q4RgTc6TTAwoL9vuUs9olZ4vjYWxdf";
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public void freeConnection(Connection c) {
        try {
            if (c != null) {
                c.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}