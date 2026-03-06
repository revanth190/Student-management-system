package com.example.Student_management_system.mapper;

import com.example.Student_management_system.DTO.StudentRequestDTO;
import com.example.Student_management_system.DTO.StudentResponseDTO;
import com.example.Student_management_system.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDTO dto) {
        return Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .dateOfBirth(dto.getDateOfBirth())
                .department(dto.getDepartment())
                .course(dto.getCourse())
                .gpa(dto.getGpa())
                .status(dto.getStatus())
                .build();
    }

    public StudentResponseDTO toDTO(Student student) {
        return StudentResponseDTO.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .dateOfBirth(student.getDateOfBirth())
                .department(student.getDepartment())
                .course(student.getCourse())
                .gpa(student.getGpa())
                .status(student.getStatus())
                .build();
    }

    public void updateEntity(StudentRequestDTO dto, Student student) {
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setDepartment(dto.getDepartment());
        student.setCourse(dto.getCourse());
        student.setGpa(dto.getGpa());
        student.setStatus(dto.getStatus());
    }
}