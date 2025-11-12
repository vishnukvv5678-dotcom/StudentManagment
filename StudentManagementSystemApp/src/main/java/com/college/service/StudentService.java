package com.college.service;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private StudentDAO dao = new StudentDAO();

    public void addStudent(Student student) {
        try {
            dao.addStudent(student);
            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayStudents() {
        try {
            List<Student> list = dao.getAllStudents();
            for (Student s : list) {
                System.out.println(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
