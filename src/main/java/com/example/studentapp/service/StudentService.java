package com.example.studentapp.service;

import com.example.studentapp.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {

    Page<Student> findAll(Pageable pageable);

    Page<Student> findByNameContaining(String name, Pageable pageable);

    Student save(Student student);

    void deleteById(Long id);

    // 新增：无分页查询
    List<Student> findAll();

    List<Student> findByNameContaining(String name);
}
