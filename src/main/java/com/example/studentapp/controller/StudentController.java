package com.example.studentapp.controller;

import com.example.studentapp.dto.PageResult;
import com.example.studentapp.dto.Result;
import com.example.studentapp.dto.StudentDTO;
import com.example.studentapp.entity.Student;
import com.example.studentapp.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询学生列表（前端分页）
     */
    @GetMapping("/page")
    public Result<PageResult<StudentDTO>> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String name,
            HttpServletRequest request
    ) {

        // ====== 权限判断（必须在最前面） ======
        String role = (String) request.getAttribute("role");
        if (!"admin".equalsIgnoreCase(role)) {
            return Result.fail(403, "无权限", null);
        }

        // ====== 🔍 关键调试打印 ======
        System.out.println("==== 进入 /students/page Controller ====");
        System.out.println("userId = " + request.getAttribute("userId"));
        System.out.println("username = " + request.getAttribute("username"));
        System.out.println("role = " + request.getAttribute("role"));
        // ============================

        Pageable pageable = PageRequest.of(page, size);

        Page<Student> studentPage = (name != null && !name.isEmpty())
                ? studentService.findByNameContaining(name, pageable)
                : studentService.findAll(pageable);

        List<StudentDTO> studentDTOList = studentPage.getContent().stream()
                .map(student -> {
                    StudentDTO dto = new StudentDTO();
                    BeanUtils.copyProperties(student, dto);
                    return dto;
                })
                .collect(Collectors.toList());

        PageResult<StudentDTO> pageResult = new PageResult<>(
                studentPage.getTotalElements(),
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalPages(),
                studentDTOList
        );

        return Result.success(pageResult);
    }

    /**
     * 获取学生列表（不分页 + 模糊查询）
     */
    @GetMapping
    public Result<?> getStudentsFlexible(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String name
    ) {
        if (page == null || size == null) {
            List<Student> students = (name != null && !name.isEmpty())
                    ? studentService.findByNameContaining(name)
                    : studentService.findAll();

            List<StudentDTO> studentDTOList = students.stream()
                    .map(student -> {
                        StudentDTO dto = new StudentDTO();
                        BeanUtils.copyProperties(student, dto);
                        return dto;
                    })
                    .collect(Collectors.toList());

            return Result.success(studentDTOList);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<Student> studentPage = (name != null && !name.isEmpty())
                ? studentService.findByNameContaining(name, pageable)
                : studentService.findAll(pageable);

        List<StudentDTO> studentDTOList = studentPage.getContent().stream()
                .map(student -> {
                    StudentDTO dto = new StudentDTO();
                    BeanUtils.copyProperties(student, dto);
                    return dto;
                })
                .collect(Collectors.toList());

        PageResult<StudentDTO> pageResult = new PageResult<>(
                studentPage.getTotalElements(),
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalPages(),
                studentDTOList
        );

        return Result.success(pageResult);
    }

    @PostMapping
    public Result<StudentDTO> addStudent(@Valid @RequestBody StudentDTO studentDTO) {
        Student student = new Student();
        BeanUtils.copyProperties(studentDTO, student);
        Student saved = studentService.save(student);

        StudentDTO dto = new StudentDTO();
        BeanUtils.copyProperties(saved, dto);

        return Result.success(dto);
    }

    @PutMapping("/{id}")
    public Result<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO
    ) {
        Student student = new Student();
        BeanUtils.copyProperties(studentDTO, student);
        student.setId(id);

        Student updated = studentService.save(student);

        StudentDTO dto = new StudentDTO();
        BeanUtils.copyProperties(updated, dto);

        return Result.success(dto);
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteById(id);
        return Result.success("学生删除成功");
    }
}
