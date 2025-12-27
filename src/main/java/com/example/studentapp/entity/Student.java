package com.example.studentapp.entity;

import lombok.Data;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer age;

    public Student() {
        // 无参构造用于 JPA 实例化
    }

    public Student(String name, Integer age) {
        this.name = name;
        this.age = age;
    }
}
