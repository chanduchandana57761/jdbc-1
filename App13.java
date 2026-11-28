import java.sql.*;
import java.util.Scanner;

public class App13 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            Scanner sc = new Scanner(System.in);

            st.executeUpdate("CREATE TABLE IF NOT EXISTS product (id INT PRIMARY KEY, name VARCHAR(50), price DOUBLE)");

            st.executeUpdate("INSERT IGNORE INTO product VALUES " +
                    "(1,'Laptop',55000),(2,'Mouse',500),(3,'Keyboard',1200)," +
                    "(4,'Mobile',18000),(5,'Headphones',2500),(6,'Monitor',12000)," +
                    "(7,'Charger',800),(8,'Tablet',15000),(9,'Speaker',3000),(10,'Camera',35000)");

            System.out.print("Enter minimum price: ");
            double min = sc.nextDouble();

            System.out.print("Enter maximum price: ");
            double max = sc.nextDouble();

            String q = "SELECT name, price FROM product WHERE price BETWEEN ? AND ?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nProducts within the price range:");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("name") + " - Rs." + rs.getDouble("price"));
            }

            if (!found)
                System.out.println("No products available in this price range.");

            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}