package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor() {

        List<Instructor> instructors =
                instructorService.getAllInstructor();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy danh sách instructor thành công",
                        instructors
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(
            @PathVariable int id) {

        Instructor instructor =
                instructorService.getInstructorById(id);

        if (instructor == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy instructor",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy instructor thành công",
                        instructor
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody Instructor instructor) {

        if (instructor == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu instructor không hợp lệ",
                            null
                    )
            );
        }

        Instructor newInstructor =
                instructorService.createInstructor(instructor);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        true,
                        "Tạo instructor thành công",
                        newInstructor
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        if (instructor == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu instructor không hợp lệ",
                            null
                    )
            );
        }

        Instructor updatedInstructor =
                instructorService.updateInstructor(id, instructor);

        if (updatedInstructor == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy instructor để cập nhật",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Cập nhật instructor thành công",
                        updatedInstructor
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(
            @PathVariable int id) {

        Instructor deletedInstructor =
                instructorService.deleteInstructorById(id);

        if (deletedInstructor == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy instructor để xóa",
                            null
                    )
            );
        }

        return ResponseEntity.status(200).body(
                new ApiResponse<>(
                        true,
                        "Xóa instructor thành công",
                        deletedInstructor
                )
        );
    }
}