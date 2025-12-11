import java.sql.*;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/atm_db";
    private static final String user = "root";
    private static final String pass = "";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Database Error: " + e);
            return null;
        }
    }
}
