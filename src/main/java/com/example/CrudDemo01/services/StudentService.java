package com.example.CrudDemo01.services;

import com.example.CrudDemo01.dtos.StudentDTO;
import com.example.CrudDemo01.entities.Address;
import com.example.CrudDemo01.entities.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    StudentDTO createStudent(StudentDTO studentDto);

    Page<StudentDTO> getAllStudents(StudentDTO studentDTO,Pageable pageable);

    StudentDTO getByID(long id);

    StudentDTO updateById(long id, StudentDTO studentDto);

    void deletedById(Long id);

    Student getStudentEntityById(Long id);
}
