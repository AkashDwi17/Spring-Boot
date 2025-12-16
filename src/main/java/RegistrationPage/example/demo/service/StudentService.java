package RegistrationPage.example.demo.service;

import RegistrationPage.example.demo.dto.LoginRequest;
import RegistrationPage.example.demo.dto.RegisterRequest;
import RegistrationPage.example.demo.entity.Student;
import RegistrationPage.example.demo.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/*
 * Service layer contains business logic
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection
    public StudentService(StudentRepository studentRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register student
    public String register(RegisterRequest request) {

        // Check email already exists
        if (studentRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already registered";
        }

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());

        // Encrypt password
        student.setPassword(passwordEncoder.encode(request.getPassword()));
        student.setRole("STUDENT");

        studentRepository.save(student);

        return "Student Registered Successfully";
    }

    // Login student
    public String login(LoginRequest request) {

        Student student = studentRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        // Compare encrypted password
        if (!passwordEncoder.matches(request.getPassword(), student.getPassword())) {
            return "Invalid Password";
        }

        return "Login Successful";
    }
}
