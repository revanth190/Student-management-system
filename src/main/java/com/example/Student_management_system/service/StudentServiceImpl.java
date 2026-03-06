package com.example.Student_management_system.service;

import com.example.Student_management_system.DTO.StudentRequestDTO;
import com.example.Student_management_system.DTO.StudentResponseDTO;
import com.example.Student_management_system.exception.ResourceNotFoundException;
import com.example.Student_management_system.mapper.StudentMapper;
import com.example.Student_management_system.model.Student;
import com.example.Student_management_system.model.Student.StudentStatus;
import com.example.Student_management_system.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public StudentResponseDTO create(StudentRequestDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + dto.getEmail());
        }
        Student saved = studentRepository.save(studentMapper.toEntity(dto));
        return studentMapper.toDTO(saved);
    }

    @Override
    public StudentResponseDTO getById(Long id) {
        return studentMapper.toDTO(findById(id));
    }

    @Override
    public List<StudentResponseDTO> getAll() {
        return studentRepository.findAll()
                .stream().map(studentMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<StudentResponseDTO> getByDepartment(String department) {
        return studentRepository.findByDepartment(department)
                .stream().map(studentMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO update(Long id, StudentRequestDTO dto) {
        Student student = findById(id);
        if (!student.getEmail().equals(dto.getEmail()) &&
            studentRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already in use: " + dto.getEmail());
        }
        studentMapper.updateEntity(dto, student);
        return studentMapper.toDTO(studentRepository.save(student));
    }

    @Override
    public StudentResponseDTO updateStatus(Long id, StudentStatus status) {
        Student student = findById(id);
        student.setStatus(status);
        return studentMapper.toDTO(studentRepository.save(student));
    }

    @Override
    public void delete(Long id) {
        studentRepository.delete(findById(id));
    }

    private Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
}