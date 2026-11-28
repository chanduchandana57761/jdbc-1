
import java.sql.*;
import java.util.Scanner;

public class PatientManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n--- PATIENT MANAGEMENT SYSTEM ---");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient By ID");
                System.out.println("4. Search Patient By Disease");
                System.out.println("5. Update Assigned Doctor");
                System.out.println("6. Delete Patient Record");
                System.out.println("7. Display Patients By Doctor");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        String insert = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setInt(3, age);
                        ps1.setString(4, disease);
                        ps1.setString(5, doctor);

                        ps1.executeUpdate();

                        System.out.println("Patient Registered Successfully");
                        break;

                    case 2:
                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM patients"
                        );

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("patient_id") + " " +
                                rs1.getString("patient_name") + " " +
                                rs1.getInt("age") + " " +
                                rs1.getString("disease") + " " +
                                rs1.getString("doctor_name")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                            "SELECT * FROM patients WHERE patient_id = ?"
                        );

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Patient ID: " + rs2.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs2.getString("patient_name"));
                            System.out.println("Age: " + rs2.getInt("age"));
                            System.out.println("Disease: " + rs2.getString("disease"));
                            System.out.println("Doctor: " + rs2.getString("doctor_name"));
                        } else {
                            System.out.println("Patient Not Found");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Disease Name: ");
                        String searchDisease = sc.nextLine();

                        PreparedStatement ps4 = con.prepareStatement(
                            "SELECT * FROM patients WHERE disease = ?"
                        );

                        ps4.setString(1, searchDisease);

                        ResultSet rs3 = ps4.executeQuery();

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("patient_id") + " " +
                                rs3.getString("patient_name") + " " +
                                rs3.getInt("age") + " " +
                                rs3.getString("disease") + " " +
                                rs3.getString("doctor_name")
                            );
                        }
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();

                        PreparedStatement ps5 = con.prepareStatement(
                            "UPDATE patients SET doctor_name = ? WHERE patient_id = ?"
                        );

                        ps5.setString(1, newDoctor);
                        ps5.setInt(2, updateId);

                        int updated = ps5.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Doctor Updated Successfully");
                        } else {
                            System.out.println("Patient Not Found");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Patient ID to Delete: ");
                        int deleteId = sc.nextInt();

                        PreparedStatement ps6 = con.prepareStatement(
                            "DELETE FROM patients WHERE patient_id = ?"
                        );

                        ps6.setInt(1, deleteId);

                        int deleted = ps6.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Patient Record Deleted Successfully");
                        } else {
                            System.out.println("Patient Not Found");
                        }
                        break;

                    case 7:
                        System.out.print("Enter Doctor Name: ");
                        String doctorName = sc.nextLine();

                        PreparedStatement ps7 = con.prepareStatement(
                            "SELECT * FROM patients WHERE doctor_name = ?"
                        );

                        ps7.setString(1, doctorName);

                        ResultSet rs4 = ps7.executeQuery();

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("patient_id") + " " +
                                rs4.getString("patient_name") + " " +
                                rs4.getInt("age") + " " +
                                rs4.getString("disease") + " " +
                                rs4.getString("doctor_name")
                            );
                        }
                        break;

                    case 8:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
