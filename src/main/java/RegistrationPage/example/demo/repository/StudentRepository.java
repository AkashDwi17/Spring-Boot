package RegistrationPage.example.demo.repository;

import RegistrationPage.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * Repository layer
 * Used to interact with database
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Custom method to find student by email
    Optional<Student> findByEmail(String email);
}
