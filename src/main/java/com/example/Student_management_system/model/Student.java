package com.example.Student_management_system.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private LocalDate dateOfBirth;

    private String department;

    private String course;

    private Double gpa;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    public enum StudentStatus {
        ACTIVE, INACTIVE, GRADUATED
    }
}