package data;

import data.interfaces.IDB;
import java.sql.Connection;
import java.sql.DriverManager;

public class PostgreeDB implements IDB {

    private final String url;
    private final String user;
    private final String password;

    public PostgreeDB(String url, String user, String password, String dbName) {
        this.url = url + "/" + dbName;
        this.user = user;
        this.password = password;
    }

    @Override
    public Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() {
    }
}
