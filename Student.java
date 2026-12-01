public class Student {

    int id;
    String name;
    double marks;

    // Constructor
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Display student details
    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Marks: " + marks);
        System.out.println("Performance: " + predictPerformance());
        System.out.println("----------------------------");
    }

    // Rule-based performance prediction
    public String predictPerformance() {

        if (marks >= 90) {
            return "Excellent";
        } else if (marks >= 75) {
            return "Good";
        } else if (marks >= 50) {
            return "Average";
        } else {
            return "Needs Improvement";
        }
    }
}
    
