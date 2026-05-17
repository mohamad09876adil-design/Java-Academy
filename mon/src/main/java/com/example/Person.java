
package com.example;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

abstract class Person {
    private String name;
    private String nationalId;
    private LocalDate birthDate;
    private String address;

    public Person(String name, String nationalId, LocalDate birthDate, String address) {
        setName(name);
        setNationalId(nationalId);
        setBirthDate(birthDate);
        setAddress(address);
    }

    protected String validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = validateText(name, "Name");
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = validateText(nationalId, "National ID");
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException("Invalid Birth Date.");
        }
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = validateText(address, "Address");
    }

    public abstract void printInfo();
}

class Student extends Person {
    private String studentId;
    private String major;
    private int level;
    private double gpa;
    private ArrayList<Enrollment> enrollments;
    public static final int MAX_CREDIT_HOURS = 18;

    public Student(String name, String nationalId, LocalDate birthDate, String address, String studentId, String major, int level) {
        super(name, nationalId, birthDate, address);
        setStudentId(studentId);
        setMajor(major);
        setLevel(level);
        this.gpa = 0.0;
        this.enrollments = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID Required");
        }
        this.studentId = studentId.trim();
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = validateText(major, "Major");
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Level must be 1-6");
        }
        this.level = level;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCurrentCreditHours() {
        int total = 0;
        for (Enrollment e : enrollments) {
            total += e.getCourse().getCreditHours();
        }
        return total;
    }

    public void registerCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course not found");
        }
        if (isAlreadyEnrolled(course.getCourseCode())) {
            throw new IllegalStateException("Already enrolled");
        }
        if (getCurrentCreditHours() + course.getCreditHours() > MAX_CREDIT_HOURS) {
            throw new IllegalStateException("Credit limit exceeded");
        }
        enrollments.add(new Enrollment(this, course));
    }

    private boolean isAlreadyEnrolled(String code) {
        for (Enrollment e : enrollments) {
            if (e.getCourse().getCourseCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    public void recordGrade(String code, double grade) {
        for (Enrollment e : enrollments) {
            if (e.getCourse().getCourseCode().equalsIgnoreCase(code)) {
                if (grade < 0 || grade > e.getCourse().getMaxGrade()) {
                    throw new IllegalArgumentException("Invalid Grade");
                }
                e.setGrade(grade);
                calculateGPA();
                return;
            }
        }
        throw new IllegalArgumentException("Not enrolled in this course");
    }

    private void calculateGPA() {
        double totalPoints = 0;
        int totalHours = 0;
        for (Enrollment e : enrollments) {
            if (e.getGrade() != null) {
                totalPoints += convertGradeToPoints(e.getGrade()) * e.getCourse().getCreditHours();
                totalHours += e.getCourse().getCreditHours();
            }
        }
        this.gpa = (totalHours == 0) ? 0 : totalPoints / totalHours;
    }

    private double convertGradeToPoints(double g) {
        if (g >= 90) return 4.0;
        if (g >= 80) return 3.0;
        if (g >= 70) return 2.0;
        if (g >= 60) return 1.0;
        return 0.0;
    }

    @Override
    public void printInfo() {
        System.out.println("--- Student Report ---");
        System.out.println("ID: " + studentId + " | Name: " + getName());
        System.out.println("Major: " + major + " | Level: " + level);
        System.out.printf("GPA: %.2f%n", gpa);
        System.out.println("Total Hours: " + getCurrentCreditHours());
        System.out.println("----------------------");
    }
}

class Professor extends Person {
    private String employeeId;
    private double salary;
    private String department;

    public Professor(String name, String nationalId, LocalDate birthDate, String address, String empId, double sal, String dep) {
        super(name, nationalId, birthDate, address);
        this.employeeId = empId;
        this.salary = sal;
        this.department = dep;
    }

    @Override
    public void printInfo() {
        System.out.println("--- Professor Info ---");
        System.out.println("Emp ID: " + employeeId + " | Name: " + getName());
        System.out.println("Dept: " + department + " | Salary: " + salary);
        System.out.println("----------------------");
    }
}

class Course {
    private String courseName;
    private String courseCode;
    private int creditHours;
    private double maxGrade;

    public Course(String name, String code, int hours, double max) {
        this.courseName = name;
        this.courseCode = code;
        this.creditHours = hours;
        this.maxGrade = max;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public double getMaxGrade() {
        return maxGrade;
    }
}

class Enrollment {
    private Student student;
    private Course course;
    private Double grade;

    public Enrollment(Student s, Course c) {
        this.student = s;
        this.course = c;
    }

    public Course getCourse() {
        return course;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double g) {
        this.grade = g;
    }
}




