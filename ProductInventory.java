import java.sql.*;
import java.util.Scanner;

public class ProductInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root",
                "password"
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
                System.out.println("1. Insert Product");
                System.out.println("2. Display All Products");
                System.out.println("3. Search Product By ID");
                System.out.println("4. Display Products By Category");
                System.out.println("5. Display Products With Stock Below 10");
                System.out.println("6. Display Total Number Of Products");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    // 1. Insert Product
                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Stock Quantity: ");
                        int stock = sc.nextInt();

                        String insertQuery =
                            "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setString(3, category);
                        ps1.setDouble(4, price);
                        ps1.setInt(5, stock);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Product Inserted Successfully!");
                        }

                        break;

                    // 2. Display All Products
                    case 2:
                        String selectQuery = "SELECT * FROM products";

                        PreparedStatement ps2 =
                            con.prepareStatement(selectQuery);

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("product_id") + " " +
                                rs1.getString("product_name") + " " +
                                rs1.getString("category") + " " +
                                rs1.getDouble("price") + " " +
                                rs1.getInt("stock_quantity")
                            );
                        }

                        break;

                    // 3. Search Product By ID
                    case 3:
                        System.out.print("Enter Product ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM products WHERE product_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Product Found:");
                            System.out.println(
                                rs2.getInt("product_id") + " " +
                                rs2.getString("product_name") + " " +
                                rs2.getString("category") + " " +
                                rs2.getDouble("price") + " " +
                                rs2.getInt("stock_quantity")
                            );
                        } else {
                            System.out.println("Product Not Found!");
                        }

                        break;

                    // 4. Display Products By Category
                    case 4:
                        sc.nextLine();

                        System.out.print("Enter Category: ");
                        String searchCategory = sc.nextLine();

                        String categoryQuery =
                            "SELECT * FROM products WHERE category = ?";

                        PreparedStatement ps4 =
                            con.prepareStatement(categoryQuery);

                        ps4.setString(1, searchCategory);

                        ResultSet rs3 = ps4.executeQuery();

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("product_id") + " " +
                                rs3.getString("product_name") + " " +
                                rs3.getString("category") + " " +
                                rs3.getDouble("price") + " " +
                                rs3.getInt("stock_quantity")
                            );
                        }

                        break;

                    // 5. Products With Stock Below 10
                    case 5:
                        String lowStockQuery =
                            "SELECT * FROM products WHERE stock_quantity < 10";

                        PreparedStatement ps5 =
                            con.prepareStatement(lowStockQuery);

                        ResultSet rs4 = ps5.executeQuery();

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("product_id") + " " +
                                rs4.getString("product_name") + " " +
                                rs4.getString("category") + " " +
                                rs4.getDouble("price") + " " +
                                rs4.getInt("stock_quantity")
                            );
                        }

                        break;

                    // 6. Total Number Of Products
                    case 6:
                        String countQuery =
                            "SELECT COUNT(*) FROM products";

                        PreparedStatement ps6 =
                            con.prepareStatement(countQuery);

                        ResultSet rs5 = ps6.executeQuery();

                        if (rs5.next()) {
                            System.out.println(
                                "Total Products: " + rs5.getInt(1)
                            );
                        }

                        break;

                    case 7:
                        System.out.println("Program Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}