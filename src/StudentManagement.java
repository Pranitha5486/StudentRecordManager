
import java.util.ArrayList;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    // Display Students
    void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
            System.out.println("-------------------");
        }
    }

    // Search Student
    void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // Update Student
    void updateStudent(int id, String name) {
        for (Student s : students) {
            if (s.id == id) {
                s.name = name;
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // Delete Student
    void deleteStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
