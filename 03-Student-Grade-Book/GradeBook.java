// MINI-PROJECT 3: GRADE BOOK
// Description: A menu-driven program to manage student grades,
// calculate the class average, find the best student,
// display passing students, and remove students by name.

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;

// Student class to store student information
class Student {

    String name;
    double grade;

    // Constructor to initialize student name and grade
    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    // Display student information with 2 decimal places
    @Override
    public String toString() {
        return name + ": " + String.format(Locale.US, "%.2f", grade);
    }
}

// Main class of the Grade Book program
public class GradeBook {

    // ArrayList to store all students
    private final ArrayList<Student> students = new ArrayList<>();

    // Display the menu and execute the selected option
    public void menu() {

        Scanner sc = new Scanner(System.in);
        int choice;

        // Repeat the menu until the user chooses option 0
        do {
            System.out.println("\n===== GRADE BOOK MENU =====");
            System.out.println("1. Add a student");
            System.out.println("2. Show every student");
            System.out.println("3. Display the class average");
            System.out.println("4. Display the best student");
            System.out.println("5. Display students with a grade of 10 or more");
            System.out.println("6. Remove a student by name");
            System.out.println("0. Quit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume the remaining newline

            // Execute the selected menu option
            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    showStudents();
                    break;

                case 3:
                    displayAverage();
                    break;

                case 4:
                    displayBestStudent();
                    break;

                case 5:
                    displayStudentsWithGrade10OrMore();
                    break;

                case 6:
                    removeStudentByName(sc);
                    break;

                case 0:
                    System.out.println("Exiting the Grade Book. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        // Close the Scanner when the program finishes
        sc.close();
    }

    // OPTION 1: Add a new student
    public void addStudent(Scanner sc) {

        System.out.print("Enter the student's name: ");
        String name = sc.nextLine().trim();

        // Ask for the grade until it is between 0 and 20
        double grade;

        do {
            System.out.print("Enter the grade (0-20): ");
            grade = sc.nextDouble();
            sc.nextLine(); // Consume the remaining newline

            if (grade < 0 || grade > 20) {
                System.out.println("Invalid grade! Enter a value between 0 and 20.");
            }

        } while (grade < 0 || grade > 20);

        // Create a new Student object and add it to the ArrayList
        students.add(new Student(name, grade));

        System.out.println("Student added successfully!");
    }

    // OPTION 2: Display all students and their grades
    public void showStudents() {

        // Check whether the ArrayList is empty
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        // Iterate through the ArrayList and display each student
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // OPTION 3: Calculate the class average
    public double average(ArrayList<Student> students) {

        double sum = 0;

        // Add all student grades
        for (Student student : students) {
            sum += student.grade;
        }

        // Return 0 if the list is empty
        if (students.isEmpty()) {
            return 0;
        }

        // Calculate and return the average
        return sum / students.size();
    }

    // Display the class average
    public void displayAverage() {

        double result = average(students);

        System.out.printf(Locale.US,
                "Class average: %.2f%n", result);
    }

    // OPTION 4: Find the student with the highest grade
    public Student best(ArrayList<Student> students) {

        // Return null if there are no students
        if (students.isEmpty()) {
            return null;
        }

        // Assume the first student has the highest grade
        Student bestStudent = students.get(0);

        // Compare the grades of all students
        for (Student student : students) {

            if (student.grade > bestStudent.grade) {
                bestStudent = student;
            }
        }

        // Return the student with the highest grade
        return bestStudent;
    }

    // Display the best student
    public void displayBestStudent() {

        Student bestStudent = best(students);

        // Check whether a best student exists
        if (bestStudent == null) {
            System.out.println("No students available.");
        } else {
            System.out.println("Best student: " + bestStudent);
        }
    }

    // OPTION 5: Display students with a grade of 10 or more
    // Also count how many students meet this condition
    public void displayStudentsWithGrade10OrMore() {

        int count = 0;

        System.out.println("\n===== STUDENTS WITH GRADE 10 OR MORE =====");

        // Check every student's grade
        for (Student student : students) {

            if (student.grade >= 10) {
                System.out.println(student);
                count++;
            }
        }

        // Display the total number of students who passed
        System.out.println("Total students with a grade of 10 or more: " + count);
    }

    // OPTION 6: Remove a student by name using an Iterator
    public void removeStudentByName(Scanner sc) {

        System.out.print("Enter the student's name to remove: ");
        String name = sc.nextLine().trim();

        // Create an Iterator to safely remove elements from the ArrayList
        Iterator<Student> iterator = students.iterator();

        // Iterate through the students
        while (iterator.hasNext()) {

            Student student = iterator.next();

            // Compare names without considering uppercase/lowercase
            if (student.name.equalsIgnoreCase(name)) {

                // Remove the matching student
                iterator.remove();

                System.out.println("Student removed successfully!");
                return;
            }
        }

        // Display a message if the student was not found
        System.out.println("Student not found.");
    }

    // Main method: Entry point of the program
    public static void main(String[] args) {

        // Create a GradeBook object and start the menu
        GradeBook gradeBook = new GradeBook();

        gradeBook.menu();
    }
}


        
        
    

