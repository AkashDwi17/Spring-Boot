package RegistrationPage.example.demo.controller;

import RegistrationPage.example.demo.dto.LoginRequest;
import RegistrationPage.example.demo.dto.RegisterRequest;
import RegistrationPage.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;

/*
 * Controller layer handles HTTP requests
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/browser-test")
    public String browserTest() {
        return "Student Registration API is running fine";
    }


    // Registration API
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return studentService.register(request);
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return studentService.login(request);
    }
}
