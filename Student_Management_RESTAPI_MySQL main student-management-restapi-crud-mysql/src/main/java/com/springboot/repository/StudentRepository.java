package com.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.model.Student;

public interface StudentRepository extends JpaRepository<Student,Long> { Optional<Student> findByEmail(String email);

List<Student> findByDepartment(String department);

List<Student> findByYear(Integer year);

List<Student> findByDepartmentAndYear(String department, Integer year);

}
