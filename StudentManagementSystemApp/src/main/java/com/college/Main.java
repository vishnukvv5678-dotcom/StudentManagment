package com.college;

import com.college.model.*;
import com.college.service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. View Courses");
            System.out.println("5. Enroll Student");
            System.out.println("6. View Enrollments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    studentService.addStudent(new Student(name, age, email));
                    break;
                case 2:
                    studentService.displayStudents();
                    break;
                case 3:
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    courseService.addCourse(new Course(cname, desc));
                    break;
                case 4:
                    courseService.displayCourses();
                    break;
                case 5:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    enrollmentService.enrollStudent(new Enrollment(sid, cid));
                    break;
                case 6:
                    enrollmentService.displayEnrollments();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
