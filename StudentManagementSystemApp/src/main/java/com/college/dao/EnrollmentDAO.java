package com.college.dao;

import com.college.model.Enrollment;
import java.sql.*;
import java.util.*;

public class EnrollmentDAO {
    public void enrollStudent(Enrollment enrollment) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String query = "INSERT INTO enrollment(student_id, course_id) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, enrollment.getStudentId());
        ps.setInt(2, enrollment.getCourseId());
        ps.executeUpdate();
        conn.close();
    }

    public List<Enrollment> getAllEnrollments() throws SQLException {
        List<Enrollment> enrollments = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM enrollment");
        while (rs.next()) {
            enrollments.add(new Enrollment(rs.getInt("id"), rs.getInt("student_id"), rs.getInt("course_id")));
        }
        conn.close();
        return enrollments;
    }
}
