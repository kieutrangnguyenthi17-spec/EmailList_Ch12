package murach.data;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionPool {

    private static ConnectionPool pool = null;
    private static HikariDataSource dataSource = null;

    private ConnectionPool() {
        HikariConfig config = new HikariConfig();

        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl == null || dbUrl.isEmpty()) {
            dbUrl = "jdbc:postgresql://dpg-dccl0aff3r2c73fttas0-a.singapore-postgres.render.com/murach_db_pxka";
            dbUser = "murach_db_pxka_user";
            dbPassword = "a9q4RgTc6TTAwoL9vuUs9olZ4vjYWxdf";
        }

        config.setJdbcUrl(dbUrl);
        config.setUsername(dbUser);
        config.setPassword(dbPassword);
        config.setDriverClassName("org.postgresql.Driver");

        config.setMaximumPoolSize(5); 
        config.setMinimumIdle(2);    
        config.setIdleTimeout(30000); 
        config.setPoolName("MurachHikariPool");

        dataSource = new HikariDataSource(config);
    }

    public static synchronized ConnectionPool getInstance() {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }

    public Connection getConnection() {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            System.out.println("Lỗi lấy connection từ pool: " + e.getMessage());
            return null;
        }
    }

    public void freeConnection(Connection c) {
        try {
            if (c != null) {
                c.close(); 
            }
        } catch (SQLException e) {
            System.out.println("Lỗi trả connection: " + e.getMessage());
        }
    }
}