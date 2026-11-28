
import java.sql.*;
import java.util.Scanner;

public class App12 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            Statement st = con.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS company");
            st.executeUpdate("USE company");

            String create = "CREATE TABLE IF NOT EXISTS employee (" +
                    "emp_id INT PRIMARY KEY, " +
                    "emp_name VARCHAR(50), " +
                    "department VARCHAR(50), " +
                    "salary DOUBLE)";

            st.executeUpdate(create);

            String insert = "INSERT IGNORE INTO employee VALUES " +
                    "(1,'Ravi','CSE',35000)," +
                    "(2,'Priya','ECE',40000)," +
                    "(3,'Kiran','CSE',30000)," +
                    "(4,'Sneha','IT',45000)," +
                    "(5,'Arjun','ECE',50000)," +
                    "(6,'Divya','CSE',55000)," +
                    "(7,'Rahul','IT',35000)," +
                    "(8,'Anu','EEE',30000)," +
                    "(9,'Manoj','CSE',40000)," +
                    "(10,'Pooja','ECE',60000)";

            st.executeUpdate(insert);

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Department: ");
            String dept = sc.nextLine();

            String select = "SELECT * FROM employee WHERE department = ?";

            PreparedStatement ps = con.prepareStatement(select);
            ps.setString(1, dept);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Department Employees ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                        rs.getString("emp_name") + " " +
                        rs.getString("department") + " " +
                        rs.getDouble("salary"));
            }

            System.out.println("\n--- Department-wise Employee Count ---");

            String count = "SELECT department, COUNT(*) AS total " +
                    "FROM employee GROUP BY department";

            rs = st.executeQuery(count);

            while (rs.next()) {
                System.out.println(
                        rs.getString("department") + " : " +
                        rs.getInt("total"));
            }

            System.out.println("\n--- Average Salary ---");

            String average = "SELECT AVG(salary) AS avg_salary FROM employee";

            rs = st.executeQuery(average);

            if (rs.next()) {
                System.out.println("Average Salary: " +
                        rs.getDouble("avg_salary"));
            }

            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
