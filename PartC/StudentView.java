package PartC;

import java.util.List;
import java.util.Scanner;

/**
 * View: Handles all user interaction.
 * It displays the menu and student data to the user and reads user input.
 */
public class StudentView {
    private Scanner scanner = new Scanner(System.in);

    public int showMenuAndGetChoice() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student Details");
        System.out.println("4. Delete Student Record");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }

    public Student getNewStudentDetails() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(scanner.nextLine());
        return new Student(id, name, department, marks);
    }

    public void displayAllStudents(List<Student> students) {
        System.out.println("\n--- List of All Students ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
    
    public int getStudentIdForOperation(String operation) {
        System.out.printf("\n--- %s Student ---\n", operation);
        System.out.print("Enter the Student ID to " + operation.toLowerCase() + ": ");
        return Integer.parseInt(scanner.nextLine());
    }

    public Student getUpdatedStudentDetails(Student existingStudent) {
        System.out.println("Enter new details (leave blank to keep current value):");

        System.out.print("Update Name [" + existingStudent.getName() + "]: ");
        String name = scanner.nextLine();
        if (name.isEmpty()) {
            name = existingStudent.getName();
        }

        System.out.print("Update Department [" + existingStudent.getDepartment() + "]: ");
        String department = scanner.nextLine();
        if (department.isEmpty()) {
            department = existingStudent.getDepartment();
        }

        System.out.print("Update Marks [" + existingStudent.getMarks() + "]: ");
        String marksStr = scanner.nextLine();
        double marks = marksStr.isEmpty() ? existingStudent.getMarks() : Double.parseDouble(marksStr);

        return new Student(existingStudent.getStudentID(), name, department, marks);
    }


    public void showMessage(String message) {
        System.out.println(message);
    }
}

