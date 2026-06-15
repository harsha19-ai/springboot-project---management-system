package com.employee.management.Controller;

import com.employee.management.Models.Student;
import com.employee.management.Response.StudentResponse;
import com.employee.management.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public String addStudent(@RequestBody Student s) {
        return studentService.addStudent(s);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable long id) {
        StudentResponse studentResponse = studentService.getStudentResponse(id);
        if (studentResponse != null) {
            return ResponseEntity.ok(studentResponse);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable long id, @RequestBody Student s1) {
        StudentResponse updatedStudent = studentService.updateStudent(id, s1);
        if (updatedStudent != null) {
            return ResponseEntity.ok(updatedStudent);
        }
        return ResponseEntity.notFound().build();
    }



}