package com.college.service;

import com.college.dao.CourseDAO;
import com.college.model.Course;
import java.sql.SQLException;
import java.util.List;

public class CourseService {
    private CourseDAO dao = new CourseDAO();

    public void addCourse(Course course) {
        try {
            dao.addCourse(course);
            System.out.println("Course added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayCourses() {
        try {
            List<Course> list = dao.getAllCourses();
            for (Course c : list) {
                System.out.println(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
