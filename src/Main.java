
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagement sm = new StudentManagement();

        int choice;

        do {
            System.out.println("\n===== EDU TRACK STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks 1: ");
                    double m1 = sc.nextDouble();

                    System.out.print("Enter Marks 2: ");
                    double m2 = sc.nextDouble();

                    System.out.print("Enter Marks 3: ");
                    double m3 = sc.nextDouble();

                    Student s = new Student(id, name, m1, m2, m3);
                    sm.addStudent(s);
                    break;

                case 2:
                    sm.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    sm.searchStudent(id);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    name = sc.next();

                    sm.updateStudent(id, name);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    sm.deleteStudent(id);
                    break;

                case 6:
                    System.out.println("Thank you for using EduTrack!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
