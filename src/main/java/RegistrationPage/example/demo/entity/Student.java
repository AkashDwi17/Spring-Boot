package RegistrationPage.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student name
    @Column(nullable = false)
    private String name;

    // Email must be unique
    @Column(nullable = false, unique = true)
    private String email;

    // Password (encrypted)
    @Column(nullable = false)
    private String password;

    // Role of user (USER / ADMIN)
    @Column(nullable = false)
    private String role;
}
