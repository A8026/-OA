package com.example.studentapp.repository;

import com.example.studentapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    /** 分页模糊查询 */
    Page<Student> findByNameContaining(String name, Pageable pageable);

    /** 无分页模糊查询 */
    List<Student> findByNameContaining(String name);
}
