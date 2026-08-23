package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Enrollment;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollment() {

        List<Enrollment> enrollments =
                enrollmentService.getAllEnrollment();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy danh sách enrollment thành công",
                        enrollments
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(
            @PathVariable int id) {

        Enrollment enrollment =
                enrollmentService.getEnrollmentById(id);

        if (enrollment == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy enrollment",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy enrollment thành công",
                        enrollment
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(
            @RequestBody Enrollment enrollment) {

        if (enrollment == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu enrollment không hợp lệ",
                            null
                    )
            );
        }

        Enrollment newEnrollment =
                enrollmentService.createEnrollment(enrollment);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        true,
                        "Tạo enrollment thành công",
                        newEnrollment
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(
            @PathVariable int id,
            @RequestBody Enrollment enrollment) {

        if (enrollment == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu enrollment không hợp lệ",
                            null
                    )
            );
        }

        Enrollment updatedEnrollment =
                enrollmentService.updateEnrollment(id, enrollment);

        if (updatedEnrollment == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy enrollment để cập nhật",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Cập nhật enrollment thành công",
                        updatedEnrollment
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollment(
            @PathVariable int id) {

        Enrollment deletedEnrollment =
                enrollmentService.deleteEnrollmentById(id);

        if (deletedEnrollment == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy enrollment để xóa",
                            null
                    )
            );
        }

        return ResponseEntity.status(200).body(
                new ApiResponse<>(
                        true,
                        "Xóa enrollment thành công",
                        deletedEnrollment
                )
        );
    }
}