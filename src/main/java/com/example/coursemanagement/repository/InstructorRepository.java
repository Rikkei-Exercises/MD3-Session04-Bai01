package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(
                1,
                "Nguyen Van An",
                "an@gmail.com"
        ));

        instructors.add(new Instructor(
                2,
                "Tran Van Binh",
                "binh@gmail.com"
        ));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(int id) {
        for (Instructor instructor : instructors) {
            if (instructor.getId() == id) {
                return instructor;
            }
        }

        return null;
    }

    public Instructor create(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(int id, Instructor instructor) {
        Instructor existingInstructor = findById(id);

        if (existingInstructor == null) {
            return null;
        }

        existingInstructor.setName(instructor.getName());
        existingInstructor.setEmail(instructor.getEmail());

        return existingInstructor;
    }

    public Instructor deleteById(int id) {
        Instructor instructor = findById(id);

        if (instructor == null) {
            return null;
        }

        instructors.remove(instructor);

        return instructor;
    }
}