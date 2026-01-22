import java.sql.*;

public static void main(String[] args) {
    String connectionUrl = "jbdc:postgresql://localhost:5432/OOP_Assik3";
    Connection con = null;
    ResultSet rs = null;
    Statement stmt = null;
    try {
        Class.forName("org.postgresql.Driver");
        con = DriverManager.getConnection(connectionUrl, "postgres", "123456789");
        stmt = con.createStatement();
        rs = stmt.executeQuery("SELECT * FROM \"Users\"");
        while (rs.next())
            System.out.println(rs.getInt("id") + " "
                    + rs.getString("name") + " " + rs.getString("surname"));
    } catch (Exception e) {
        System.out.println("Exception occurred!");
    } finally {
        try {
             con.close();
        }catch (Exception e){
            System.out.println("Finished!");
        }
    }
    System.out.println("Finished!");
}
