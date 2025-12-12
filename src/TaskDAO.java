 import java.sql.*;
import java.util.*;

public class TaskDAO {

    public void addTask(String title) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO tasks(title) VALUES(?)");
            ps.setString(1, title);
            ps.executeUpdate();
            System.out.println("Task added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTasks() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM tasks");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("title") + " | Completed: " +
                                   rs.getBoolean("completed"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void markCompleted(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE tasks SET completed = TRUE WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Marked as completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
