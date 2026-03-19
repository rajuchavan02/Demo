package com.example.CrudDemo01.services;

import com.example.CrudDemo01.advice.ResourceNotFoundException;
import com.example.CrudDemo01.dtos.StudentDTO;
import com.example.CrudDemo01.entities.Address;
import com.example.CrudDemo01.entities.Student;
import com.example.CrudDemo01.mappers.StudentMapper;
import com.example.CrudDemo01.repositorys.AddressRepository;
import com.example.CrudDemo01.repositorys.StudentRepository;
import com.example.CrudDemo01.specifications.StudentSpecification;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentDTO createStudent(StudentDTO studentDto) {

        Student student = StudentMapper.dtoToEntity(studentDto);
        Student save = studentRepository.save(student);
        return StudentMapper.entityToDto(save);

    }

    public Page<StudentDTO> getAllStudents(StudentDTO studentDTO, Pageable pageable) {
        return studentRepository.findAll(
                StudentSpecification.buildStudentSpecification(studentDTO), pageable
        ).map(StudentMapper::entityToDto);
    }


    public StudentDTO getByID(long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student id not found" + id));
        return StudentMapper.entityToDto(student);
    }


    public StudentDTO updateById(long id, StudentDTO studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
//
//        if (studentDto.getAddressId() != null) {
//            Address address = addressRepo.findById(studentDto.getAddressId())
//                    .orElseThrow(() -> new ResourceNotFoundException("Address not found"));
//            student.setAddressList(List.of(address));
//        }

        StudentMapper.updateStudentEntity(student, studentDto);
        Student updated = studentRepository.save(student);

        return StudentMapper.entityToDto(updated);
    }

    public void deletedById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public Student getStudentEntityById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student Not Found"));
    }

}
