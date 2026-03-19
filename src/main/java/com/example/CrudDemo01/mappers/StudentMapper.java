package com.example.CrudDemo01.mappers;

import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.dtos.StudentDTO;
import com.example.CrudDemo01.entities.Address;
import com.example.CrudDemo01.entities.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMapper {

      // ENTITY ➜ DTO
    public static StudentDTO entityToDto(Student student) {

        if (student == null) {
            return null;
        }
        StudentDTO studentDto = new StudentDTO();
        studentDto.setName(student.getName());
        studentDto.setEmail(student.getEmail());
        studentDto.setPhone(student.getPhone());

        if (student.getAddressList() != null) {
            List<AddressDTO> addressDto = student.getAddressList()
                    .stream()
                    .map(address -> {
                        AddressDTO dto = new AddressDTO();
                        dto.setPinCodeId(address.getPinCode().getId());
//                        dto.setCityId(address.getCity().getId());
//                        dto.setStateId(address.getState().getId());
                        return dto;
                    }).collect(Collectors.toList());
            studentDto.setAddressList(addressDto);
        }
        return studentDto;
    }


      // DTO ➜ ENTITY (CREATE)
    public static Student dtoToEntity(StudentDTO studentDto) {
        if (studentDto == null) {
            return null;
        }
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPhone(studentDto.getPhone());
        return student;
    }

    public static Student updateStudentEntity(Student student, StudentDTO studentDto) {

        if (student == null || studentDto == null) {
            return student;
        }
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPhone(studentDto.getPhone());
       // student.setAddressList((List<Address>) address);
        // Address update handled in Service layer
        return student;
    }
}
