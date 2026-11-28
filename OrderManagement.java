
import java.sql.*;
import java.util.Scanner;

public class OrderManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping_db",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n--- ORDER MANAGEMENT SYSTEM ---");
                System.out.println("1. Insert New Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Search Order By ID");
                System.out.println("4. Display Customer Orders");
                System.out.println("5. Update Order Status");
                System.out.println("6. Display Pending Orders");
                System.out.println("7. Delete Cancelled Order");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Order ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customer = sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String product = sc.nextLine();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Total Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Order Status: ");
                        String status = sc.nextLine();

                        String insert = "INSERT INTO orders VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, id);
                        ps1.setString(2, customer);
                        ps1.setString(3, product);
                        ps1.setInt(4, quantity);
                        ps1.setDouble(5, amount);
                        ps1.setString(6, status);

                        ps1.executeUpdate();

                        System.out.println("Order Inserted Successfully");
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                            "SELECT * FROM orders"
                        );

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("order_id") + " " +
                                rs.getString("customer_name") + " " +
                                rs.getString("product_name") + " " +
                                rs.getInt("quantity") + " " +
                                rs.getDouble("total_amount") + " " +
                                rs.getString("order_status")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Order ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM orders WHERE order_id = ?"
                        );

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Order ID: " + rs2.getInt("order_id"));
                            System.out.println("Customer: " + rs2.getString("customer_name"));
                            System.out.println("Product: " + rs2.getString("product_name"));
                            System.out.println("Quantity: " + rs2.getInt("quantity"));
                            System.out.println("Amount: " + rs2.getDouble("total_amount"));
                            System.out.println("Status: " + rs2.getString("order_status"));
                        } else {
                            System.out.println("Order Not Found");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        PreparedStatement ps3 = con.prepareStatement(
                            "SELECT * FROM orders WHERE customer_name = ?"
                        );

                        ps3.setString(1, name);

                        ResultSet rs3 = ps3.executeQuery();

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("order_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getString("product_name") + " " +
                                rs3.getString("order_status")
                            );
                        }
                        break;

                    case 5:
                        System.out.print("Enter Order ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Order Status: ");
                        String newStatus = sc.nextLine();

                        PreparedStatement ps4 = con.prepareStatement(
                            "UPDATE orders SET order_status = ? WHERE order_id = ?"
                        );

                        ps4.setString(1, newStatus);
                        ps4.setInt(2, updateId);

                        int updated = ps4.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Order Status Updated Successfully");
                        } else {
                            System.out.println("Order Not Found");
                        }
                        break;

                    case 6:
                        Statement st2 = con.createStatement();

                        ResultSet rs4 = st2.executeQuery(
                            "SELECT * FROM orders WHERE order_status = 'Pending'"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("order_id") + " " +
                                rs4.getString("customer_name") + " " +
                                rs4.getString("product_name") + " " +
                                rs4.getString("order_status")
                            );
                        }
                        break;

                    case 7:
                        System.out.print("Enter Cancelled Order ID: ");
                        int deleteId = sc.nextInt();

                        PreparedStatement ps5 = con.prepareStatement(
                            "DELETE FROM orders WHERE order_id = ? AND order_status = 'Cancelled'"
                        );

                        ps5.setInt(1, deleteId);

                        int deleted = ps5.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Cancelled Order Deleted Successfully");
                        } else {
                            System.out.println("Cancelled Order Not Found");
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
