/*
 * Question: Build a simple Student Management System using ArrayList.
 *           Supports: Add student, Display all students, Search by roll number, Delete student.
 * Sample Input: Menu-driven program
 * Expected Output: Depends on user choice
 */

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static class Student {
        int rollNumber;
        String name;
        int age;
        double marks;

        Student(int rollNumber, String name, int age, double marks) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.age = age;
            this.marks = marks;
        }

        public String toString() {
            return "Roll No: " + rollNumber + " | Name: " + name
                    + " | Age: " + age + " | Marks: " + marks;
        }
    }

    static ArrayList<Student> studentList = new ArrayList<>();

    static void addStudent(Scanner sc) {
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        studentList.add(new Student(roll, name, age, marks));
        System.out.println("Student added successfully.");
    }

    static void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    static void searchStudent(Scanner sc) {
        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();
        boolean found = false;

        for (Student s : studentList) {
            if (s.rollNumber == roll) {
                System.out.println("Student found: " + s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with roll number " + roll + " not found.");
        }
    }

    static void deleteStudent(Scanner sc) {
        System.out.print("Enter roll number to delete: ");
        int roll = sc.nextInt();
        Student toRemove = null;

        for (Student s : studentList) {
            if (s.rollNumber == roll) {
                toRemove = s;
                break;
            }
        }

        if (toRemove != null) {
            studentList.remove(toRemove);
            System.out.println("Student with roll number " + roll + " deleted successfully.");
        } else {
            System.out.println("Student with roll number " + roll + " not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        } while (choice != 5);

        sc.close();
    }
}
