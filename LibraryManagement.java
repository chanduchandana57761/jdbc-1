
import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String insertQuery =
                "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Available Copies: ");
            int copies = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, author);
            ps.setString(4, category);
            ps.setInt(5, copies);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book Added Successfully!");
            }

            System.out.println("\n--- All Books ---");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM books"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("book_id") + " " +
                    rs.getString("book_name") + " " +
                    rs.getString("author") + " " +
                    rs.getString("category") + " " +
                    rs.getInt("available_copies")
                );
            }

            System.out.print("\nEnter Book ID to Search: ");
            int searchId = sc.nextInt();

            String searchQuery =
                "SELECT * FROM books WHERE book_id = ?";

            PreparedStatement searchPs =
                con.prepareStatement(searchQuery);

            searchPs.setInt(1, searchId);

            ResultSet searchRs = searchPs.executeQuery();

            if (searchRs.next()) {

                System.out.println("\nBook Found!");

                System.out.println(
                    "Book Name: " +
                    searchRs.getString("book_name")
                );

                System.out.println(
                    "Author: " +
                    searchRs.getString("author")
                );

                System.out.println(
                    "Category: " +
                    searchRs.getString("category")
                );

                System.out.println(
                    "Available Copies: " +
                    searchRs.getInt("available_copies")
                );

            } else {
                System.out.println("Book ID does not exist!");
            }

            System.out.print("\nEnter Author Name to Search: ");
            sc.nextLine();
            String searchAuthor = sc.nextLine();

            String authorQuery =
                "SELECT * FROM books WHERE author = ?";

            PreparedStatement authorPs =
                con.prepareStatement(authorQuery);

            authorPs.setString(1, searchAuthor);

            ResultSet authorRs = authorPs.executeQuery();

            System.out.println("\n--- Books By Author ---");

            boolean found = false;

            while (authorRs.next()) {
                found = true;

                System.out.println(
                    authorRs.getInt("book_id") + " " +
                    authorRs.getString("book_name") + " " +
                    authorRs.getString("author")
                );
            }

            if (!found) {
                System.out.println("No Books Found!");
            }

            System.out.print("\nEnter Category: ");
            String searchCategory = sc.nextLine();

            String categoryQuery =
                "SELECT * FROM books WHERE category = ?";

            PreparedStatement categoryPs =
                con.prepareStatement(categoryQuery);

            categoryPs.setString(1, searchCategory);

            ResultSet categoryRs = categoryPs.executeQuery();

            System.out.println("\n--- Books By Category ---");

            found = false;

            while (categoryRs.next()) {
                found = true;

                System.out.println(
                    categoryRs.getInt("book_id") + " " +
                    categoryRs.getString("book_name") + " " +
                    categoryRs.getInt("available_copies")
                );
            }

            if (!found) {
                System.out.println("No Books Found!");
            }

            System.out.print("\nEnter Book ID to Update Copies: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Available Copies: ");
            int newCopies = sc.nextInt();

            String updateQuery =
                "UPDATE books SET available_copies = ? WHERE book_id = ?";

            PreparedStatement updatePs =
                con.prepareStatement(updateQuery);

            updatePs.setInt(1, newCopies);
            updatePs.setInt(2, updateId);

            int updateResult = updatePs.executeUpdate();

            if (updateResult > 0) {
                System.out.println("Available Copies Updated Successfully!");
            } else {
                System.out.println("Book ID does not exist!");
            }

            System.out.println("\n--- Books With Zero Available Copies ---");

            ResultSet zeroRs = st.executeQuery(
                "SELECT * FROM books WHERE available_copies = 0"
            );

            found = false;

            while (zeroRs.next()) {
                found = true;

                System.out.println(
                    zeroRs.getInt("book_id") + " " +
                    zeroRs.getString("book_name") + " " +
                    zeroRs.getString("author")
                );
            }

            if (!found) {
                System.out.println("All Books Are Available!");
            }

            zeroRs.close();
            categoryRs.close();
            categoryPs.close();
            authorRs.close();
            authorPs.close();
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
