
package com.example;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class UniversityManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Professor> professors = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new UniversityManagementSystem().start();
    }

    public void start() {
        boolean run = true;
        while (run) {
            System.out.println("\n[1]Add Student [2]Add Prof [3]Add Course [4]Enroll [5]Grade [6]Report [7]Exit");
            System.out.print("Select Option: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> addProfessor();
                    case 3 -> addCourse();
                    case 4 -> enroll();
                    case 5 -> grade();
                    case 6 -> report();
                    case 7 -> {
                        run = false;
                        System.out.println("Exiting System...");
                    }
                    default -> System.out.println("Invalid Option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addStudent() {
        students.add(new Student(
                read("Name: "),
                read("National ID: "),
                LocalDate.parse(read("Birth (yyyy-mm-dd): ")),
                read("Address: "),
                read("Student ID: "),
                read("Major: "),
                Integer.parseInt(read("Level: "))
        ));
        System.out.println("Student Added.");
    }

    private void addProfessor() {
        professors.add(new Professor(
                read("Name: "),
                read("National ID: "),
                LocalDate.parse(read("Birth: ")),
                read("Address: "),
                read("Employee ID: "),
                Double.parseDouble(read("Salary: ")),
                read("Dept: ")
        ));
        System.out.println("Professor Added.");
    }

    private void addCourse() {
        courses.add(new Course(
                read("Course Name: "),
                read("Course Code: "),
                Integer.parseInt(read("Hours: ")),
                Double.parseDouble(read("Max Grade: "))
        ));
        System.out.println("Course Added.");
    }

    private void enroll() {
        Student s = findS(read("Student ID: "));
        Course c = findC(read("Course Code: "));
        if (s != null && c != null) {
            s.registerCourse(c);
            System.out.println("Enrollment Successful.");
        } else {
            System.out.println("Student or Course not found.");
        }
    }

    private void grade() {
        Student s = findS(read("Student ID: "));
        if (s != null) {
            s.recordGrade(read("Course Code: "), Double.parseDouble(read("Grade: ")));
            System.out.println("Grade Recorded.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private void report() {
        Student s = findS(read("Student ID: "));
        if (s != null) {
            s.printInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    private String read(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    private Student findS(String id) {
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    private Course findC(String c) {
        for (Course cr : courses) {
            if (cr.getCourseCode().equals(c)) {
                return cr;
            }
        }
        return null;
    }
}
        