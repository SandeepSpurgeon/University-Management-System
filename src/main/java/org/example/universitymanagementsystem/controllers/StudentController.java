package org.example.universitymanagementsystem.controllers;

import org.example.universitymanagementsystem.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class StudentController {

    private final StudentService studentService;

    private final Logger logger = Logger.getLogger(StudentController.class.getName());


    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/student/data")
    public void run() {
        logger.info("Inside run method");

        this.studentService.addStudent();
        this.studentService.addCourseAndProfessor();
        this.studentService.fetchProfessorAndCourse();
        this.studentService.enrollment();
        this.studentService.fetchEnrollments();

    }

}
