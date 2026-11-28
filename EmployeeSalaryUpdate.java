
import java.sql.*;
import java.util.Scanner;

public class EmployeeSalaryUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            System.out.println("\n--- All Employees ---");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM employees"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("designation") + " " +
                    rs.getDouble("salary") + " " +
                    rs.getString("department")
                );
            }

            System.out.print("\nEnter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String updateQuery =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps =
                con.prepareStatement(updateQuery);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\nSalary Updated Successfully!");

                String searchQuery =
                    "SELECT * FROM employees WHERE employee_id = ?";

                PreparedStatement searchPs =
                    con.prepareStatement(searchQuery);

                searchPs.setInt(1, id);

                ResultSet searchRs = searchPs.executeQuery();

                if (searchRs.next()) {

                    System.out.println("\n--- Updated Employee Information ---");

                    System.out.println(
                        "Employee ID: " +
                        searchRs.getInt("employee_id")
                    );

                    System.out.println(
                        "Employee Name: " +
                        searchRs.getString("employee_name")
                    );

                    System.out.println(
                        "Designation: " +
                        searchRs.getString("designation")
                    );

                    System.out.println(
                        "Salary: " +
                        searchRs.getDouble("salary")
                    );

                    System.out.println(
                        "Department: " +
                        searchRs.getString("department")
                    );
                }

                searchRs.close();
                searchPs.close();

            } else {

                System.out.println("Employee ID does not exist!");
            }

            rs.close();
            st.close();
            ps.close();
            con.close();

            System.out.println("\nDatabase Connection Closed!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
