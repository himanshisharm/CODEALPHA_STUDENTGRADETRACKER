import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class GradeTracker {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
    }

    public void showSummary() {
        if (students.isEmpty()) {
            System.out.println("No students to show.");
            return;
        }

        double total = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;

        System.out.println("\n--- Student Summary Report ---");
        for (Student s : students) {
            System.out.println("Name: " + s.name + ", Marks: " + s.marks);
            total += s.marks;
            if (s.marks > highest) highest = s.marks;
            if (s.marks < lowest) lowest = s.marks;
        }

        double average = total / students.size();
        System.out.println("\nTotal Students: " + students.size());
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }

    public static void main(String[] args) {
        GradeTracker tracker = new GradeTracker();
        Scanner sc = new Scanner(System.in);

        System.out.println("📘 Student Grade Tracker 📘");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Student");
            System.out.println("2. Show Summary");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter student marks: ");
                    double marks = sc.nextDouble();
                    tracker.addStudent(name, marks);
                    System.out.println("Student added successfully.");
                    break;
                case 2:
                    tracker.showSummary();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}