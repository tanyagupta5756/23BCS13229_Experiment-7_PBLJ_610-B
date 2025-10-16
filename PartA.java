import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class PartA {
    private static final String DB_URL = "jdbc:mysql://bytexldb.com:5051/db_43zu8rkap";
    private static final String USER = "user_43zu8rkap";
    private static final String PASS = "p43zu8rkap";
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            System.out.println("Successfully connected to the database.");
            String sqlQuery = "SELECT EmpID, Name, Salary FROM Employee";
            System.out.println("Executing query: " + sqlQuery);    
            ResultSet rs = stmt.executeQuery(sqlQuery);
            System.out.println("\n--- Employee Records ---");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.print("ID: " + id);
                System.out.print(", Name: " + name);
                System.out.println(", Salary: " + String.format("%.2f", salary));
            }
            System.out.println("------------------------\n");
        } catch (SQLException e) {
            // Handle any potential SQL errors
            System.err.println("Database connection error!");
            e.printStackTrace();
        }
    }
}
