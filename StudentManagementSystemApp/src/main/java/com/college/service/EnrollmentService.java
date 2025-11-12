package com.college.service;

import com.college.dao.EnrollmentDAO;
import com.college.model.Enrollment;
import java.sql.SQLException;
import java.util.List;

public class EnrollmentService {
    private EnrollmentDAO dao = new EnrollmentDAO();

    public void enrollStudent(Enrollment enrollment) {
        try {
            dao.enrollStudent(enrollment);
            System.out.println("Student enrolled successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayEnrollments() {
        try {
            List<Enrollment> list = dao.getAllEnrollments();
            for (Enrollment e : list) {
                System.out.println(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
