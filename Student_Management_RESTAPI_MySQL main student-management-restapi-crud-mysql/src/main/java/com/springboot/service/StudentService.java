package com.springboot.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.model.Student;
import com.springboot.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
    private StudentRepository repository;

    // ✅ CONDITION 3: Duplicate Email Validation
    public Object saveStudent(Student student) {

        if (repository.findByEmail(student.getEmail()).isPresent()) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Email already exists");
            return error;
        }
        return repository.save(student);
    }

    // ✅ CONDITION 4: Empty Database Handling
    public Object getAllStudents() {

        List<Student> students = repository.findAll();

        if (students.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "No students found");
            return response;
        }
        return students;
    }

    // READ BY ID
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // SEARCH
    public Object searchStudents(String department, Integer year) {

        List<Student> students;

        if (department != null && year != null) {
            students = repository.findByDepartmentAndYear(department, year);
        } else if (department != null) {
            students = repository.findByDepartment(department);
        } else if (year != null) {
            students = repository.findByYear(year);
        } else {
            students = repository.findAll();
        }

        if (students.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "No students found");
            return response;
        }
        return students;
    }

    // UPDATE
    public Object updateStudent(Long id, Student student) {

        Student existing = repository.findById(id).orElse(null);

        if (existing == null) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Student not found");
            return response;
        }

        if (student.getEmail() != null &&
            repository.findByEmail(student.getEmail()).isPresent()) {

            Map<String, String> error = new HashMap<>();
            error.put("message", "Email already exists");
            return error;
        }

        if (student.getName() != null)
            existing.setName(student.getName());

        if (student.getEmail() != null)
            existing.setEmail(student.getEmail());

        if (student.getAge() != null)
            existing.setAge(student.getAge());

        if (student.getDepartment() != null)
            existing.setDepartment(student.getDepartment());

        if (student.getYear() != null)
            existing.setYear(student.getYear());

        return repository.save(existing);
    }

    // DELETE
    public Map<String, String> deleteStudent(Long id) {
        repository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");
        return response;
    }
}
