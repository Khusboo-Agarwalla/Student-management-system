package src;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final Map<Integer, Student> studentMap = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-loaded records for demonstration
        studentMap.put(101, new Student(101, "Rahul Roy", "CSE", 8.85));
        studentMap.put(102, new Student(102, "Sneha Sen", "ECE", 9.12));

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting application.");
                    return;
                }
                default -> System.out.println("Invalid selection. Try again.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("Student with ID " + id + " already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter CGPA: ");
        double cgpa = scanner.nextDouble();

        studentMap.put(id, new Student(id, name, dept, cgpa));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        studentMap.values().forEach(System.out::println);
    }

    private static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = scanner.nextInt();
        Student student = studentMap.get(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();

        if (studentMap.remove(id) != null) {
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Student ID not found.");
        }
    }
}