package data.interfaces;
import data.interfaces.IDB;
import java.sql.*;

public class PostgreeDB implements IDB {
    @Override
    public Connection getConnection() throws SQLException, ClassNotFoundException {
        String connectionUrl="jbdc:postgresql://localhost:5432/OOP_Assik3";
        try{
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection(connectionUrl,"postgres","123456789");
            return con;
        }catch (Exception e){
            System.out.println(e);
            return null;
        }
    }
}
