import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PartB {

    // --- Your Nimbus Database Credentials ---
    private static final String DB_URL = "jdbc:mysql://bytexldb.com:5051/db_43zu8rkap";
    private static final String USER = "user_43zu8rkap";
    private static final String PASS = "p43zu8rkap";
    // ----------------------------------------

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // A single connection is opened and used for all operations.
            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
                System.out.println("Successfully connected to the database.");
                
                boolean exit = false;
                while (!exit) {
                    printMenu();
                    System.out.print("Enter your choice: ");
                    try {
                        int choice = scanner.nextInt();
                        scanner.nextLine(); // consume newline

                        switch (choice) {
                            case 1:
                                createProduct(conn, scanner);
                                break;
                            case 2:
                                readProducts(conn);
                                break;
                            case 3:
                                updateProduct(conn, scanner);
                                break;
                            case 4:
                                deleteProduct(conn, scanner);
                                break;
                            case 5:
                                exit = true;
                                System.out.println("Exiting application.");
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.nextLine(); // clear the invalid input
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Product Management Menu ---");
        System.out.println("1. Create a new product");
        System.out.println("2. Display all products");
        System.out.println("3. Update a product");
        System.out.println("4. Delete a product");
        System.out.println("5. Exit");
        System.out.println("-----------------------------");
    }

    private static void createProduct(Connection conn, Scanner scanner) {
        System.out.println("\n-- Enter New Product Details --");
        try {
            System.out.print("Product ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Product Name: ");
            String name = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();

            String sql = "INSERT INTO Product (ProductID, ProductName, Price, Quantity) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.setString(2, name);
                pstmt.setDouble(3, price);
                pstmt.setInt(4, quantity);
                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Product created successfully!");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input format. Please try again.");
            scanner.nextLine(); // clear the invalid input
        } catch (SQLException e) {
            System.err.println("Error creating product: " + e.getMessage());
        }
    }

    private static void readProducts(Connection conn) {
        System.out.println("\n--- All Product Records ---");
        String sql = "SELECT ProductID, ProductName, Price, Quantity FROM Product";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            boolean found = false;
            while (rs.next()) {
                found = true;
                int id = rs.getInt("ProductID");
                String name = rs.getString("ProductName");
                double price = rs.getDouble("Price");
                int quantity = rs.getInt("Quantity");
                System.out.printf("ID: %d, Name: %s, Price: %.2f, Quantity: %d%n", id, name, price, quantity);
            }
            if (!found) {
                System.out.println("No products found in the database.");
            }
            System.out.println("---------------------------");
        } catch (SQLException e) {
            System.err.println("Error reading products: " + e.getMessage());
        }
    }

    private static void updateProduct(Connection conn, Scanner scanner) {
        try {
            System.out.print("\nEnter the Product ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter new Price: ");
            double newPrice = scanner.nextDouble();
            System.out.print("Enter new Quantity: ");
            int newQuantity = scanner.nextInt();
            scanner.nextLine();

            conn.setAutoCommit(false); // Start transaction

            String sql = "UPDATE Product SET Price = ?, Quantity = ? WHERE ProductID = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setDouble(1, newPrice);
                pstmt.setInt(2, newQuantity);
                pstmt.setInt(3, id);
                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    conn.commit(); // Commit transaction
                    System.out.println("Product updated successfully!");
                } else {
                    System.out.println("Product with ID " + id + " not found.");
                    conn.rollback(); // Rollback if no rows were affected
                }
            } catch (SQLException e) {
                conn.rollback(); // Rollback on error
                System.err.println("Error updating product: " + e.getMessage());
            } finally {
                conn.setAutoCommit(true); // End transaction
            }
        } catch (InputMismatchException | SQLException e) {
            System.out.println("Invalid input or database error. Please try again.");
            if (e instanceof InputMismatchException) scanner.nextLine();
        }
    }

    private static void deleteProduct(Connection conn, Scanner scanner) {
        try {
            System.out.print("\nEnter the Product ID to delete: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            conn.setAutoCommit(false); // Start transaction

            String sql = "DELETE FROM Product WHERE ProductID = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    conn.commit(); // Commit transaction
                    System.out.println("Product deleted successfully!");
                } else {
                    System.out.println("Product with ID " + id + " not found.");
                    conn.rollback(); // Rollback if no rows were affected
                }
            } catch (SQLException e) {
                conn.rollback(); // Rollback on error
                System.err.println("Error deleting product: " + e.getMessage());
            } finally {
                conn.setAutoCommit(true); // End transaction
            }
        } catch (InputMismatchException | SQLException e) {
            System.out.println("Invalid input or database error. Please try again.");
            if (e instanceof InputMismatchException) scanner.nextLine();
        }
    }
}

