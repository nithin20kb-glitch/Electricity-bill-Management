import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== Electricity Billing System =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Bills");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    viewBills();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }
        }
    }

    static void addCustomer() {

        try {

            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();

            double amount = units * 5;

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customer(name, units, amount) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, units);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");
            System.out.println("Bill Amount = " + amount);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void viewBills() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customer";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nID\tNAME\tUNITS\tAMOUNT");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getInt("units") + "\tRs" +
                        rs.getDouble("amount"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}