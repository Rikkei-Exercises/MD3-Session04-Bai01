package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse() {

        List<Course> courses = courseService.getAllCourse();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy danh sách course thành công",
                        courses
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(
            @PathVariable int id) {

        Course course = courseService.getCourseById(id);

        if (course == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy course",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Lấy course thành công",
                        course
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(
            @RequestBody Course course) {

        if (course == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu course không hợp lệ",
                            null
                    )
            );
        }

        Course newCourse = courseService.createCourse(course);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        true,
                        "Tạo course thành công",
                        newCourse
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable int id,
            @RequestBody Course course) {

        if (course == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            false,
                            "Dữ liệu course không hợp lệ",
                            null
                    )
            );
        }

        Course updatedCourse =
                courseService.updateCourse(id, course);

        if (updatedCourse == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy course để cập nhật",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Cập nhật course thành công",
                        updatedCourse
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(
            @PathVariable int id) {

        Course deletedCourse =
                courseService.deleteCourseById(id);

        if (deletedCourse == null) {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(
                            false,
                            "Không tìm thấy course để xóa",
                            null
                    )
            );
        }

        return ResponseEntity.status(200).body(
                new ApiResponse<>(
                        true,
                        "Xóa course thành công",
                        deletedCourse
                )
        );
    }
}