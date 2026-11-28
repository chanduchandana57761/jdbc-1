
import java.sql.*;
import java.util.Scanner;

public class App15 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            Statement st = con.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS college");
            st.executeUpdate("USE college");

            String create = "CREATE TABLE IF NOT EXISTS attendance (" +
                    "attendance_id INT PRIMARY KEY, " +
                    "student_id INT, " +
                    "student_name VARCHAR(100), " +
                    "total_classes INT, " +
                    "attended_classes INT, " +
                    "attendance_percentage DOUBLE)";

            st.executeUpdate(create);

            String insert = "INSERT IGNORE INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insert);

            int[] ids = {1, 2, 3, 4, 5};
            String[] names = {"Ravi", "Priya", "Kiran", "Sneha", "Arjun"};
            int[] total = {50, 45, 50, 40, 30};
            int[] attended = {40, 30, 46, 35, 20};

            for (int i = 0; i < ids.length; i++) {
                double percentage = (attended[i] * 100.0) / total[i];

                ps.setInt(1, ids[i]);
                ps.setInt(2, ids[i]);
                ps.setString(3, names[i]);
                ps.setInt(4, total[i]);
                ps.setInt(5, attended[i]);
                ps.setDouble(6, percentage);

                ps.addBatch();
            }

            ps.executeBatch();

            System.out.println("\n--- All Attendance Records ---");

            String display = "SELECT * FROM attendance";
            ResultSet rs = st.executeQuery(display);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("attendance_id") + " " +
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getInt("total_classes") + " " +
                        rs.getInt("attended_classes") + " " +
                        rs.getDouble("attendance_percentage"));
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Student ID to search: ");
            int searchId = sc.nextInt();

            String search = "SELECT * FROM attendance WHERE student_id = ?";

            PreparedStatement ps2 = con.prepareStatement(search);
            ps2.setInt(1, searchId);

            rs = ps2.executeQuery();

            System.out.println("\n--- Student Attendance ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getInt("total_classes") + " " +
                        rs.getInt("attended_classes") + " " +
                        rs.getDouble("attendance_percentage") + "%");
            }

            System.out.print("\nEnter Student ID to update: ");
            int updateId = sc.nextInt();

            String find = "SELECT total_classes, attended_classes " +
                    "FROM attendance WHERE student_id = ?";

            PreparedStatement ps3 = con.prepareStatement(find);
            ps3.setInt(1, updateId);

            rs = ps3.executeQuery();

            if (rs.next()) {
                int totalClasses = rs.getInt("total_classes") + 1;
                int attendedClasses = rs.getInt("attended_classes");

                System.out.print("Did the student attend the new class? (1 = Yes, 0 = No): ");
                int status = sc.nextInt();

                if (status == 1) {
                    attendedClasses++;
                }

                double percentage = (attendedClasses * 100.0) / totalClasses;

                String update = "UPDATE attendance SET total_classes = ?, " +
                        "attended_classes = ?, attendance_percentage = ? " +
                        "WHERE student_id = ?";

                PreparedStatement ps4 = con.prepareStatement(update);

                ps4.setInt(1, totalClasses);
                ps4.setInt(2, attendedClasses);
                ps4.setDouble(3, percentage);
                ps4.setInt(4, updateId);

                int rows = ps4.executeUpdate();

                if (rows > 0) {
                    System.out.println("Attendance updated successfully!");
                    System.out.println("New Attendance Percentage: " + percentage + "%");
                }

                ps4.close();

            } else {
                System.out.println("Student not found");
            }

            System.out.println("\n--- Students Below 75% Attendance ---");

            String below = "SELECT * FROM attendance WHERE attendance_percentage < 75";

            rs = st.executeQuery(below);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getDouble("attendance_percentage") + "%");
            }

            System.out.println("\n--- Students Above 90% Attendance ---");

            String above = "SELECT * FROM attendance WHERE attendance_percentage > 90";

            rs = st.executeQuery(above);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getDouble("attendance_percentage") + "%");
            }

            ps.close();
            ps2.close();
            ps3.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
