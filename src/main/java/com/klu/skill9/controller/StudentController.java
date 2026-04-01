package com.klu.skill9.controller;

import com.klu.skill9.entity.Student;
import com.klu.skill9.exception.StudentNotFoundException;
import com.klu.skill9.exception.InvalidInputException;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    // Dummy data
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        // Invalid input example
        if (id <= 0) {
            throw new InvalidInputException("Invalid student ID. ID must be positive.");
        }

        // Only ID = 1 exists
        if (id != 1) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        return new Student(1, "Keerthana");
    }
}