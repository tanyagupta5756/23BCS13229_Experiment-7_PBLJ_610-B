package PartC;
import java.util.InputMismatchException;
import java.util.List;

/**
 * Main application class.
 * This class ties the Model, View, and Controller together and runs the application loop.
 */
public class Main {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        StudentView view = new StudentView();

        boolean running = true;
        while (running) {
            try {
                int choice = view.showMenuAndGetChoice();
                switch (choice) {
                    case 1: // Add Student
                        Student newStudent = view.getNewStudentDetails();
                        if (controller.addStudent(newStudent)) {
                            view.showMessage("Student added successfully!");
                        } else {
                            view.showMessage("Failed to add student. ID might already exist.");
                        }
                        break;
                    case 2: // View All Students
                        List<Student> students = controller.getAllStudents();
                        view.displayAllStudents(students);
                        break;
                    case 3: // Update Student
                        int updateId = view.getStudentIdForOperation("Update");
                        Student studentToUpdate = controller.getStudentById(updateId);
                        if(studentToUpdate != null){
                             Student updatedStudent = view.getUpdatedStudentDetails(studentToUpdate);
                             if(controller.updateStudent(updatedStudent)){
                                 view.showMessage("Student details updated successfully!");
                             } else {
                                 view.showMessage("Failed to update student details.");
                             }
                        } else {
                            view.showMessage("Student with ID " + updateId + " not found.");
                        }
                        break;
                    case 4: // Delete Student
                        int deleteId = view.getStudentIdForOperation("Delete");
                        if (controller.deleteStudent(deleteId)) {
                            view.showMessage("Student record deleted successfully!");
                        } else {
                            view.showMessage("Failed to delete student. ID not found.");
                        }
                        break;
                    case 5: // Exit
                        running = false;
                        break;
                    default:
                        view.showMessage("Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException | NumberFormatException e) {
                view.showMessage("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                view.showMessage("An unexpected error occurred: " + e.getMessage());
            }
        }

        controller.closeConnection();
        view.showMessage("Exiting application. Goodbye!");
    }
}

