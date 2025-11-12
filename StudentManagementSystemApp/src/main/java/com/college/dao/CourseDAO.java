package com.college.dao;

import com.college.model.Course;
import java.sql.*;
import java.util.*;

public class CourseDAO {
    public void addCourse(Course course) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String query = "INSERT INTO course(name, description) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, course.getName());
        ps.setString(2, course.getDescription());
        ps.executeUpdate();
        conn.close();
    }

    public List<Course> getAllCourses() throws SQLException {
        List<Course> courses = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM course");
        while (rs.next()) {
            courses.add(new Course(rs.getInt("id"), rs.getString("name"), rs.getString("description")));
        }
        conn.close();
        return courses;
    }
}
