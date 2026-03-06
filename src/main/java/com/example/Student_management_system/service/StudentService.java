package com.example.Student_management_system.service;

import com.example.Student_management_system.DTO.StudentRequestDTO;
import com.example.Student_management_system.DTO.StudentResponseDTO;
import com.example.Student_management_system.model.Student.StudentStatus;

import java.util.List;

public interface StudentService {

    StudentResponseDTO create(StudentRequestDTO dto);

    StudentResponseDTO getById(Long id);

    List<StudentResponseDTO> getAll();

    List<StudentResponseDTO> getByDepartment(String department);

    StudentResponseDTO update(Long id, StudentRequestDTO dto);

    StudentResponseDTO updateStatus(Long id, StudentStatus status);

    void delete(Long id);
}