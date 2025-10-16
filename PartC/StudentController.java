package PartC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller: Manages the application's logic and database operations.
 * It acts as the bridge between the Model and the View.
 */
public class StudentController {

    // --- Database connection details from your screenshot ---
    private static final String DB_URL = "jdbc:mysql://bytexldb.com:5051/db_43zu8rkap";
    private static final String DB_USER = "user_43zu8rkap";
    private static final String DB_PASSWORD = "p43zu8rkap";

    private Connection connection;

    public StudentController() {
        try {
            // Establish connection to the database
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            createStudentTableIfNotExists();
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            // Exit if we can't connect to the database
            System.exit(1);
        }
    }
    
    // Create the 'Student' table if it doesn't already exist
    private void createStudentTableIfNotExists() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS Student (" +
                "studentID INT PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "department VARCHAR(50), " +
                "marks DOUBLE)";

        try (Statement statement = connection.createStatement()) {
            statement.execute(createTableSQL);
        } catch (SQLException e) {
            System.err.println("Error creating table: " + e.getMessage());
        }
    }


    // Add a new student record to the database
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO Student (studentID, name, department, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, student.getStudentID());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getDepartment());
            pstmt.setDouble(4, student.getMarks());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    // Retrieve all student records from the database
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM Student";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("studentID"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("marks")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
        return students;
    }
    
    // Retrieve a single student by their ID
    public Student getStudentById(int studentId) {
        String sql = "SELECT * FROM Student WHERE studentID = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt("studentID"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("marks")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student by ID: " + e.getMessage());
        }
        return null; // Return null if not found
    }

    // Update an existing student's details
    public boolean updateStudent(Student student) {
        String sql = "UPDATE Student SET name = ?, department = ?, marks = ? WHERE studentID = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getDepartment());
            pstmt.setDouble(3, student.getMarks());
            pstmt.setInt(4, student.getStudentID());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            return false;
        }
    }

    // Delete a student record from the database
    public boolean deleteStudent(int studentID) {
        String sql = "DELETE FROM Student WHERE studentID = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentID);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    // Close the database connection
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}


