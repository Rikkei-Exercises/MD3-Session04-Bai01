package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(
                1,
                "Java Spring Boot",
                "ACTIVE",
                1
        ));

        courses.add(new Course(
                2,
                "ReactJS",
                "ACTIVE",
                2
        ));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }

        return null;
    }

    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(int id, Course course) {
        Course existingCourse = findById(id);

        if (existingCourse == null) {
            return null;
        }

        existingCourse.setTitle(course.getTitle());
        existingCourse.setStatus(course.getStatus());
        existingCourse.setInstructorId(course.getInstructorId());

        return existingCourse;
    }

    public Course deleteById(int id) {
        Course course = findById(id);

        if (course == null) {
            return null;
        }

        courses.remove(course);

        return course;
    }
}