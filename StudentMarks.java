
import java.sql.*;
import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String insertQuery =
                "INSERT INTO student_marks VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            System.out.print("Enter Mark ID: ");
            int markId = sc.nextInt();

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            String result = marks >= 35 ? "Pass" : "Fail";

            ps.setInt(1, markId);
            ps.setInt(2, studentId);
            ps.setString(3, subject);
            ps.setInt(4, marks);
            ps.setString(5, result);

            int insertResult = ps.executeUpdate();

            if (insertResult > 0) {
                System.out.println("Student Marks Inserted Successfully!");
            }

            System.out.println("\n--- All Student Marks ---");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM student_marks"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("mark_id") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("subject") + " " +
                    rs.getInt("marks") + " " +
                    rs.getString("result")
                );
            }

            System.out.print("\nEnter Student ID to Search: ");
            int searchId = sc.nextInt();

            String searchQuery =
                "SELECT * FROM student_marks WHERE student_id = ?";

            PreparedStatement searchPs =
                con.prepareStatement(searchQuery);

            searchPs.setInt(1, searchId);

            ResultSet searchRs = searchPs.executeQuery();

            if (searchRs.next()) {

                System.out.println("\nStudent Marks Found!");

                do {
                    System.out.println(
                        "Subject: " +
                        searchRs.getString("subject")
                    );

                    System.out.println(
                        "Marks: " +
                        searchRs.getInt("marks")
                    );

                    System.out.println(
                        "Result: " +
                        searchRs.getString("result")
                    );

                } while (searchRs.next());

            } else {
                System.out.println("Student ID does not exist!");
            }

            System.out.println("\n--- Students Scored Above 80 ---");

            ResultSet highRs = st.executeQuery(
                "SELECT * FROM student_marks WHERE marks > 80"
            );

            while (highRs.next()) {
                System.out.println(
                    highRs.getInt("student_id") + " " +
                    highRs.getString("subject") + " " +
                    highRs.getInt("marks")
                );
            }

            System.out.println("\n--- Failed Students ---");

            ResultSet failRs = st.executeQuery(
                "SELECT * FROM student_marks WHERE marks < 35"
            );

            while (failRs.next()) {
                System.out.println(
                    failRs.getInt("student_id") + " " +
                    failRs.getString("subject") + " " +
                    failRs.getInt("marks")
                );
            }

            System.out.print("\nEnter Student ID to Update Marks: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int newMarks = sc.nextInt();

            String newResult = newMarks >= 35 ? "Pass" : "Fail";

            String updateQuery =
                "UPDATE student_marks SET marks = ?, result = ? WHERE student_id = ?";

            PreparedStatement updatePs =
                con.prepareStatement(updateQuery);

            updatePs.setInt(1, newMarks);
            updatePs.setString(2, newResult);
            updatePs.setInt(3, updateId);

            int updateResult = updatePs.executeUpdate();

            if (updateResult > 0) {
                System.out.println("Marks Updated Successfully!");
            } else {
                System.out.println("Student ID does not exist!");
            }

            System.out.println("\n--- Highest Marks ---");

            ResultSet maxRs = st.executeQuery(
                "SELECT MAX(marks) AS highest_marks FROM student_marks"
            );

            if (maxRs.next()) {
                System.out.println(
                    "Highest Marks: " +
                    maxRs.getInt("highest_marks")
                );
            }

            maxRs.close();
            highRs.close();
            failRs.close();
            searchRs.close();
            searchPs.close();
            updatePs.close();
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
