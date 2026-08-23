package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(
                1,
                "Nguyen Van Nam",
                1
        ));

        enrollments.add(new Enrollment(
                2,
                "Tran Van Hung",
                2
        ));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }

        return null;
    }

    public Enrollment create(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(int id, Enrollment enrollment) {
        Enrollment existingEnrollment = findById(id);

        if (existingEnrollment == null) {
            return null;
        }

        existingEnrollment.setStudentName(enrollment.getStudentName());
        existingEnrollment.setCourseId(enrollment.getCourseId());

        return existingEnrollment;
    }

    public Enrollment deleteById(int id) {
        Enrollment enrollment = findById(id);

        if (enrollment == null) {
            return null;
        }

        enrollments.remove(enrollment);

        return enrollment;
    }
}