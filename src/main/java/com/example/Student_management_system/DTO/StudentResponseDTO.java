package com.example.Student_management_system.DTO;

import com.example.Student_management_system.model.Student.StudentStatus;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String department;
    private String course;
    private Double gpa;
    private StudentStatus status;
}