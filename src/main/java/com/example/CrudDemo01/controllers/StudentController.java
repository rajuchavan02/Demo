package com.example.CrudDemo01.controllers;

import com.example.CrudDemo01.dtos.StudentDTO;
import com.example.CrudDemo01.entities.Address;
import com.example.CrudDemo01.entities.Student;
import com.example.CrudDemo01.services.StudentService;
import com.example.CrudDemo01.services.StudentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stud")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO studentDto) {
        StudentDTO student = studentService.createStudent(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @GetMapping
    public ResponseEntity<Page<StudentDTO>> getAllStudents(
            @RequestBody(required = false) StudentDTO studentDTO,
//            @RequestBody(required = false) Address address,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "5") int size,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortDir) {

        Sort sort = null;
        if (sortDir.equalsIgnoreCase("ASC")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<StudentDTO> studentPage = studentService.getAllStudents(studentDTO,pageable);
        return ResponseEntity.ok(studentPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable long id) {
        StudentDTO student = studentService.getByID(id);
        return ResponseEntity.ok(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentById(@PathVariable long id, @RequestBody StudentDTO studentDto) {
        StudentDTO student = studentService.updateById(id, studentDto);
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        studentService.deletedById(id);
        return ResponseEntity.notFound().build();
    }

}
