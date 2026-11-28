
import java.sql.*;
import java.util.Scanner;

public class BankAccountManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String insertQuery =
                "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Type: ");
            String type = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setDouble(4, balance);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Bank Account Created Successfully!");
            }

            System.out.println("\n--- All Bank Accounts ---");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM bank_accounts"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("account_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("account_type") + " " +
                    rs.getDouble("balance")
                );
            }

            System.out.print("\nEnter Account ID to Search: ");
            int searchId = sc.nextInt();

            String searchQuery =
                "SELECT * FROM bank_accounts WHERE account_id = ?";

            PreparedStatement searchPs =
                con.prepareStatement(searchQuery);

            searchPs.setInt(1, searchId);

            ResultSet searchRs = searchPs.executeQuery();

            if (searchRs.next()) {

                System.out.println("\nAccount Found!");

                System.out.println(
                    "Customer Name: " +
                    searchRs.getString("customer_name")
                );

                System.out.println(
                    "Account Type: " +
                    searchRs.getString("account_type")
                );

                System.out.println(
                    "Balance: " +
                    searchRs.getDouble("balance")
                );

                System.out.println("\n1. Deposit Money");
                System.out.println("2. Withdraw Money");

                System.out.print("Enter Your Choice: ");
                int choice = sc.nextInt();

                double currentBalance =
                    searchRs.getDouble("balance");

                if (choice == 1) {

                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {

                        double newBalance = currentBalance + deposit;

                        String updateQuery =
                            "UPDATE bank_accounts SET balance = ? WHERE account_id = ?";

                        PreparedStatement updatePs =
                            con.prepareStatement(updateQuery);

                        updatePs.setDouble(1, newBalance);
                        updatePs.setInt(2, searchId);

                        updatePs.executeUpdate();

                        System.out.println("Money Deposited Successfully!");

                        System.out.println(
                            "Updated Balance: " + newBalance
                        );

                        updatePs.close();

                    } else {
                        System.out.println("Invalid Deposit Amount!");
                    }

                } else if (choice == 2) {

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {

                        System.out.println("Invalid Withdrawal Amount!");

                    } else if (withdraw > currentBalance) {

                        System.out.println("Insufficient Balance!");
                        System.out.println(
                            "Available Balance: " + currentBalance
                        );

                    } else {

                        double newBalance = currentBalance - withdraw;

                        String updateQuery =
                            "UPDATE bank_accounts SET balance = ? WHERE account_id = ?";

                        PreparedStatement updatePs =
                            con.prepareStatement(updateQuery);

                        updatePs.setDouble(1, newBalance);
                        updatePs.setInt(2, searchId);

                        updatePs.executeUpdate();

                        System.out.println("Money Withdrawn Successfully!");

                        System.out.println(
                            "Updated Balance: " + newBalance
                        );

                        updatePs.close();
                    }

                } else {
                    System.out.println("Invalid Choice!");
                }

            } else {

                System.out.println("Account ID does not exist!");
            }

            searchRs.close();
            searchPs.close();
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
