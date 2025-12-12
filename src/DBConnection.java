import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/todo_db";
            String user = "root";
            String pass = "Dude@123";

            conn = DriverManager.getConnection(url, user, pass);

        } catch (Exception e) {
            System.out.println("Database Error: ");
            e.printStackTrace();
        }
        return conn;
    }
}
