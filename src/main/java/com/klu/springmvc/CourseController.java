package com.klu.springmvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {

        if (course.getTitle() == null || course.getTitle().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Course title cannot be empty");
        }

        service.addCourse(course);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Course Added Successfully");
    }

    // ✅ READ ALL
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    // ✅ READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id) {

        Course course = service.getCourseById(id);

        if (course == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok(course);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                         @RequestBody Course updatedCourse) {

        Course course = service.updateCourse(id, updatedCourse);

        if (course == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok("Course Updated Successfully");
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {

        boolean deleted = service.deleteCourse(id);

        if (!deleted) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok("Course Deleted Successfully");
    }

    // ✅ SEARCH
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title) {

        List<Course> courses = service.searchByTitle(title);

        if (courses.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No Courses Found");
        }

        return ResponseEntity.ok(courses);
    }
}
