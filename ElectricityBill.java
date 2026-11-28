import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String pass = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement st = con.createStatement();
            Scanner sc = new Scanner(System.in);

            st.executeUpdate("CREATE TABLE IF NOT EXISTS electricity_bills (bill_id INT PRIMARY KEY, customer_name VARCHAR(100), units_consumed INT, amount DOUBLE, payment_status VARCHAR(20))");

            String q = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            System.out.print("Enter Bill ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Units: ");
            int units = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Payment Status: ");
            String status = sc.nextLine();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, status);
            ps.executeUpdate();

            ResultSet rs = st.executeQuery("SELECT * FROM electricity_bills");
            System.out.println("\nAll Electricity Bills:");
            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getDouble(4) + " " + rs.getString(5));

            System.out.print("\nEnter Bill ID to search: ");
            int sid = sc.nextInt();
            ps = con.prepareStatement("SELECT * FROM electricity_bills WHERE bill_id=?");
            ps.setInt(1, sid);
            rs = ps.executeQuery();

            if (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getDouble(4) + " " + rs.getString(5));
            else
                System.out.println("Bill not found");

            rs = st.executeQuery("SELECT * FROM electricity_bills WHERE payment_status='Unpaid'");
            System.out.println("\nUnpaid Bills:");
            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(4));

            rs = st.executeQuery("SELECT * FROM electricity_bills WHERE units_consumed>200");
            System.out.println("\nCustomers consuming more than 200 units:");
            while (rs.next())
                System.out.println(rs.getString(2) + " " + rs.getInt(3));

            System.out.print("\nEnter Bill ID to update: ");
            int uid = sc.nextInt();
            ps = con.prepareStatement("UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?");
            ps.setInt(1, uid);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Payment updated successfully");
            else
                System.out.println("Bill not found");

            rs = st.executeQuery("SELECT SUM(amount) FROM electricity_bills WHERE payment_status='Unpaid'");
            if (rs.next())
                System.out.println("Total unpaid amount: " + rs.getDouble(1));

            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
