package Project;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    static class Student {
        String name;
        ArrayList<Double> grades = new ArrayList<>();

        Student(String name) {
            this.name = name;
        }

        void addGrade(double grade) {
            grades.add(grade);
        }

        double average() {
            if (grades.isEmpty()) return 0;

            double total = 0;
            for (double grade : grades) {
                total += grade;
            }
            return total / grades.size();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\nStudent Grade Tracker");
            System.out.println("1. Add student");
            System.out.println("2. Add grade");
            System.out.println("3. View students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine(); // consume the newline

            switch (choice) {
                case 1:
                    System.out.print("Student name: ");
                    String name = input.nextLine();
                    students.add(new Student(name));
                    System.out.println("Student added.");
                    break;

                case 2:
                    System.out.print("Student name: ");
                    String studentName = input.nextLine();
                    Student student = findStudent(students, studentName);

                    if (student == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("Grade (0-100): ");
                    double grade = input.nextDouble();
                    input.nextLine();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Enter a grade from 0 to 100.");
                    } else {
                        student.addGrade(grade);
                        System.out.println("Grade added.");
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : students) {
                            System.out.printf(
                                    "%s | Grades: %s | Average: %.2f%n",
                                    s.name, s.grades, s.average()
                            );
                        }
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Choose an option from 1 to 4.");
            }
        }
    }

    static Student findStudent(ArrayList<Student> students, String name) {
        for (Student student : students) {
            if (student.name.equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }
}
