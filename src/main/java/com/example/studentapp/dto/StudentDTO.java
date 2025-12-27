package com.example.studentapp.dto;

import lombok.Data;
import javax.validation.constraints.*;


@Data
public class StudentDTO {

    private Long id;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotNull(message = "年龄不能为空")
    @Min(value = 1, message = "年龄必须大于 0")
    private Integer age;

    // ✅ 无参构造用于 JSON 反序列化
    public StudentDTO() {
    }

    // ✅ 必须添加：用于 JPA DTO 投影查询的完整构造器
    public StudentDTO(Long id, String name, Integer age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
