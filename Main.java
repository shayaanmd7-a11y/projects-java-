import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT PERFORMANCE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by Marks");
            System.out.println("7. Calculate Average Marks");
            System.out.println("8. Predict Student Performance");
            System.out.println("9. Count Students");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    sortStudents();
                    break;

                case 7:
                    calculateAverage();
                    break;

                case 8:
                    predictStudent();
                    break;

                case 9:
                    System.out.println("Total Students: " + students.size());
                    break;

                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }

    // Add student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        Student s = new Student(id, name, marks);
        students.add(s);

        System.out.println("Student added successfully!");
    }

    // View all students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search student
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Find student by ID
    static Student findStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }

        return null;
    }

    // Update student
    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter New Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        s.marks = marks;

        System.out.println("Student updated successfully!");
    }

    // Delete student
    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Sort students by marks
    static void sortStudents() {

        students.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("Students sorted by marks (lowest to highest):");

        viewStudents();
    }

    // Calculate average marks
    static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double average = total / students.size();

        System.out.println("Average Marks: " + average);
    }

    // Predict performance
    static void predictStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            System.out.println("Student: " + s.name);
            System.out.println("Predicted Performance: "
                    + s.predictPerformance());
        } else {
            System.out.println("Student not found!");
        }
    }
}
    
