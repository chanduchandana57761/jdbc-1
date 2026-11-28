import java.sql.*;
import java.util.Scanner;

public class App11 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            Statement st = con.createStatement();
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS college");
            st.executeUpdate("USE college");

            String create = "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "department VARCHAR(30), " +
                    "marks INT)";

            st.executeUpdate(create);
            String insert = "INSERT IGNORE INTO student VALUES " +
                    "(1,'Ravi','CSE',85)," +
                    "(2,'Priya','ECE',90)," +
                    "(3,'Kiran','CSE',78)," +
                    "(4,'Sneha','IT',88)," +
                    "(5,'Arjun','ECE',75)," +
                    "(6,'Divya','CSE',92)," +
                    "(7,'Rahul','IT',80)," +
                    "(8,'Anu','EEE',70)," +
                    "(9,'Manoj','CSE',82)," +
                    "(10,'Pooja','ECE',95)";

            st.executeUpdate(insert);
            System.out.println("\n--- All Student Records ---");

            String display = "SELECT * FROM student";
            ResultSet rs = st.executeQuery(display);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("department") + " " +
                        rs.getInt("marks"));
            }
            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Student ID to delete: ");
            int id = sc.nextInt();
            String delete = "DELETE FROM student WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(delete);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record deleted successfully!");
            } else {
                System.out.println("No student record found. No record deleted.");
            }

            System.out.println("\n--- Remaining Student Records ---");

            rs = st.executeQuery(display);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("department") + " " +
                        rs.getInt("marks"));
            }
            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("error");
        }
    }
}