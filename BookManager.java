import java.sql.*;
import java.util.Scanner;

public class BookManager {

    static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    static final String USER = "system";
    static final String PASS = "manager";

    public static void main(String[] args) {

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connected to Oracle DB successfully!");

            // ✅ Create table if not exists
            Statement stmt = con.createStatement();
            try {
                stmt.executeUpdate(
                    "CREATE TABLE Book (" +
                    "BookId NUMBER PRIMARY KEY, " +
                    "Title VARCHAR2(100), " +
                    "Author VARCHAR2(100), " +
                    "Price NUMBER(10,2))"
                );
                System.out.println("Table 'Book' created successfully!");
            } catch (Exception e) {
                System.out.println("Table already exists.");
            }

            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Insert Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by Title");
                System.out.println("4. Display Books by Author");
                System.out.println("5. Update Book Price");
                System.out.println("6. Delete Book");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter BookId: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        PreparedStatement ps1 = con.prepareStatement(
                                "INSERT INTO Book VALUES (?, ?, ?, ?)");
                        ps1.setInt(1, id);
                        ps1.setString(2, title);
                        ps1.setString(3, author);
                        ps1.setDouble(4, price);

                        ps1.executeUpdate();
                        System.out.println("Book inserted!");
                        ps1.close();
                        break;

                    case 2:
                        ResultSet rs2 = con.createStatement()
                                .executeQuery("SELECT * FROM Book");

                        System.out.println("BookId | Title | Author | Price");
                        while (rs2.next()) {
                            System.out.println(rs2.getInt(1) + " | " +
                                    rs2.getString(2) + " | " +
                                    rs2.getString(3) + " | " +
                                    rs2.getDouble(4));
                        }
                        rs2.close();
                        break;

                    case 3:
                        System.out.print("Enter Title: ");
                        String t = sc.nextLine();

                        PreparedStatement ps3 = con.prepareStatement(
                                "SELECT * FROM Book WHERE Title LIKE ?");
                        ps3.setString(1, "%" + t + "%");

                        ResultSet rs3 = ps3.executeQuery();
                        while (rs3.next()) {
                            System.out.println(rs3.getInt(1) + " | " +
                                    rs3.getString(2) + " | " +
                                    rs3.getString(3) + " | " +
                                    rs3.getDouble(4));
                        }
                        rs3.close();
                        ps3.close();
                        break;

                    case 4:
                        System.out.print("Enter Author: ");
                        String a = sc.nextLine();

                        PreparedStatement ps4 = con.prepareStatement(
                                "SELECT * FROM Book WHERE Author LIKE ?");
                        ps4.setString(1, "%" + a + "%");

                        ResultSet rs4 = ps4.executeQuery();
                        while (rs4.next()) {
                            System.out.println(rs4.getInt(1) + " | " +
                                    rs4.getString(2) + " | " +
                                    rs4.getString(3) + " | " +
                                    rs4.getDouble(4));
                        }
                        rs4.close();
                        ps4.close();
                        break;

                    case 5:
                        System.out.print("Enter BookId: ");
                        int bid = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        PreparedStatement ps5 = con.prepareStatement(
                                "UPDATE Book SET Price=? WHERE BookId=?");
                        ps5.setDouble(1, newPrice);
                        ps5.setInt(2, bid);

                        int rows = ps5.executeUpdate();
                        System.out.println(rows > 0 ? "Updated!" : "Not found!");

                        ps5.close();
                        break;

                    case 6:
                        System.out.print("Enter BookId: ");
                        int did = sc.nextInt();

                        PreparedStatement ps6 = con.prepareStatement(
                                "DELETE FROM Book WHERE BookId=?");
                        ps6.setInt(1, did);

                        int del = ps6.executeUpdate();
                        System.out.println(del > 0 ? "Deleted!" : "Not found!");

                        ps6.close();
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 7);

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
