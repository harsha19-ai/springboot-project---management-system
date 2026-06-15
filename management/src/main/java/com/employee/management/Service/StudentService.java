package com.employee.management.Service;

import com.employee.management.Request.AddressDTO;
import com.employee.management.Models.Student;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.Response.StudentResponse;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream().map(this::mapTOUSerResponse).toList();
    }

    public String addStudent(Student s) {
        studentRepository.save(s);
        return "Successfully added";
    }

    public Student getStudent(long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public StudentResponse getStudentResponse(long id) {
        return studentRepository.findById(id).map(this::mapTOUSerResponse).orElse(null);
    }

    public StudentResponse updateStudent(long id, Student s1) {
        Student student=studentRepository.findById(id).orElse(null);
        if (student == null) {
            return null;
        }
        student.setFirstName(s1.getFirstName());
        student.setLastName(s1.getLastName());
        student.setPhone(s1.getPhone());
        student.setEmail(s1.getEmail());
        student.setAddress(s1.getAddress());
        Student updatedStudent=studentRepository.save(student);
        return mapTOUSerResponse(updatedStudent);
    }

    private StudentResponse mapTOUSerResponse(Student student) {
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setId(student.getId());
        studentResponse.setFirstName(student.getFirstName());
        studentResponse.setLastName(student.getLastName());
        studentResponse.setPhone(student.getPhone());
        studentResponse.setEmail(student.getEmail());
        studentResponse.setAddress(AddressDTO.fromAddress(student.getAddress()));
        return studentResponse;
    }
    
}