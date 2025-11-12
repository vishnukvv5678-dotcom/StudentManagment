package com.college.dao;

import com.college.model.Student;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    public void addStudent(Student student) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String query = "INSERT INTO student(name, age, email) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, student.getName());
        ps.setInt(2, student.getAge());
        ps.setString(3, student.getEmail());
        ps.executeUpdate();
        conn.close();
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM student");
        while (rs.next()) {
            students.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("email")));
        }
        conn.close();
        return students;
    }
}
